import { Component, OnInit } from '@angular/core';
import { NeedService } from '../need.service';
import { LoginService } from '../login.service';
import { Need } from '../need';
import { finalize } from 'rxjs';
import { ChangeDetectorRef } from '@angular/core';
import { UpdateService } from '../update.service';
import { NeedsLogService } from '../needslog.service';
@Component({
  selector: 'app-basket',
  templateUrl: './basket.component.html',
  styleUrls: ['./basket.component.css'], // Fixed typo: 'styleUrl' -> 'styleUrls'
})
export class BasketComponent implements OnInit {
  basket: Map<Need, Number> = new Map();
  needs: Need[] = [];
  totalPrice: number = 0;

  constructor(
    private needService: NeedService,
    private userService: LoginService,
    private updateService: UpdateService,
    private needsLogService: NeedsLogService
  ) {}

  ngOnInit(): void {
    console.log('oninit');
    // Fetch needs when component initialize
    this.getNeeds();
    this.updateService.basketUpdated$.subscribe(() => {
      this.updateBasket(); // <-- Will be called every time cupboard adds an item
    });
  }

  updateBasket(): void {
    let newBasket = new Map();
    let i = 0;
    this.totalPrice=0;
    this.needs.forEach((need) => {
      this.userService
        .getBasket()
        .subscribe((basket) =>
          Object.entries(basket).forEach((kvp) => {
            let id = parseInt(kvp[0]);
            let quant = kvp[1];
            if (need.id == id) {
              newBasket.set(need, quant);
              this.totalPrice+=need.cost*quant;
            }
          })
        );
        this.basket=newBasket;
    });
  }

  getNeeds(): void {
    this.needService
      .getNeeds()
      .pipe(finalize(() => this.updateBasket()))
      .subscribe({
        next: (needs: Need[]) => (this.needs = needs),
      });
  }

  removeFromBasket(need_id: number, quantity: number = 100): void {
    // ADD PERAMETERS
    this.userService.removeFromBasket(need_id, quantity).subscribe((User) => {
      this.updateBasket();
    });
  }

  checkout(): void {
    this.createNeedsLog();
    this.userService.checkout().pipe(finalize(()=>{
      this.updateService.notifyProgressUpdate();
    })).subscribe((User) => {
      this.updateBasket();
    });
  }
  createNeedsLog(): void {
    const currentDate = new Date();
    const formattedDate = currentDate.toLocaleString(); // This will give a readable date and time string
    //@ts-ignore
    let logMessage: string = `Helper [${this.userService.getCurrentUser()?.Username}] donated: `;
  
    this.basket.forEach((quantity, need) => {
      // Create the message for each need in the basket, including the date and time
      logMessage += ` ${quantity} ${need.name}(s), `;
    });

    logMessage=logMessage.slice(0,logMessage.length-2)+` on ${formattedDate}`
    this.needsLogService.addLog(logMessage).subscribe({
      next: (response) => console.log('Log created:', response),
      error: (err) => console.error('Error creating log:', err),
    });
  }
  
}
