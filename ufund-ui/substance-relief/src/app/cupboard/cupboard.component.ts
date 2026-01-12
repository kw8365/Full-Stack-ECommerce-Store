import { Component, OnInit } from '@angular/core';
import { NeedService } from '../need.service';
import { LoginService } from '../login.service';
import { Need } from '../need';
import { BasketComponent } from '../basket/basket.component';
import { UpdateService } from '../update.service';
import { finalize } from 'rxjs';

@Component({
  selector: 'app-cupboard',
  templateUrl: './cupboard.component.html',
  styleUrls: ['./cupboard.component.css'] // Fixed typo: 'styleUrl' -> 'styleUrls'
})
export class CupboardComponent implements OnInit {
  needs: Need[] = []; // Array to hold all the needs
  filteredNeeds: Need[] = []; // Array to hold filtered needs
  searchTerm: string = ''; // Property to hold the search term
  isAdmin: boolean = false;

  constructor(private needService: NeedService, private userService: LoginService, private updateService: UpdateService) {}

  ngOnInit(): void {
    this.getNeeds(); // Fetch needs when component initializes
    this.updateService.cupboardUpdated$.subscribe(() => {
      this.getNeeds(); // <-- Will be called every time cupboard changes
    });
    this.updateService.adminId$.subscribe(()=>{
      this.isAdmin=this.updateService.getAdmin();
    });
  }

  // Fetch all needs from the backend
  getNeeds(): void {
    this.needService.getNeeds()
      .subscribe(needs => {
        this.needs = needs; // Assign fetched needs to the 'needs' array
        this.filteredNeeds = [...this.needs]; // Initialize filteredNeeds with all needs
      });
  }

  // Filter needs based on the search term
  filterNeeds(): void {
    if (!this.searchTerm) {
      this.filteredNeeds = [...this.needs]; // If search term is empty, show all needs
    } else {
      const lowerCaseSearchTerm = this.searchTerm.toLowerCase();
      this.filteredNeeds = this.needs.filter(need =>
        need.name.toLowerCase().includes(lowerCaseSearchTerm) || // Filter by name
        need.description.toLowerCase().includes(lowerCaseSearchTerm) // Filter by description
      );
    }
  }

  // Add a need to the user's basket
  addToBasket(need_id: number, quantity: number): void {
    console.log('Adding to basket:', need_id, quantity);
    this.userService.addToBasket(need_id, quantity).subscribe((User)=>this.updateService.notifyBasketUpdate());
  }
}
