import { Component, OnInit } from '@angular/core';
import { NeedService } from '../need.service';
import { Need } from '../need';
import { LoginService } from '../login.service';
import { User } from '../user';
import { Router } from '@angular/router';
import { UpdateService } from '../update.service';

@Component({
  selector: 'app-helper',
  templateUrl: './helper.component.html',
  styleUrl: './helper.component.css'
})
export class HelperComponent {
  needs: Need[] = [];

  name: string = '';
  cost: number = 0;
  priority: number = 0;
  description: string = '';
  id: number = 0;

  idRemove: number = 0;

  editId: number = 0;
  editName: string = '';
  editCost: number = 0;
  editPriority: number = 0;
  editDescription: string = '';

  constructor(private needService: NeedService,
    private loginService: LoginService, 
    private router: Router,
    private updateService: UpdateService){}

  ngOnInit(): void {
    this.getNeeds(); 
    if (!this.loginService.getCurrentUser()) {
      this.router.navigate(['/login']);
    }
    if (this.isAdmin() === true) {
      this.router.navigate(['/admin-k']);
    }
    this.updateService.setAdmin(false);
  }

  getNeeds(): void {
    this.needService.getNeeds().subscribe(needs => (this.needs = needs));
  }

  isAdmin(): boolean {
    const isAdmin = this.loginService.getCurrentUser()?.isAdmin;
    return isAdmin ? isAdmin : false;
  }
}
