import { Component, OnInit } from '@angular/core';
import { NeedService } from '../need.service';
import { Need } from '../need';
import { LoginService } from '../login.service';
import { User } from '../user';
import { Router } from '@angular/router';
import { UpdateService } from '../update.service';
import { finalize } from 'rxjs';

@Component({
  selector: 'app-admin-k',
  templateUrl: './admin-k.component.html',
  styleUrl: './admin-k.component.css',
})
export class AdminKComponent implements OnInit {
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

  constructor(
    private needService: NeedService,
    private loginService: LoginService,
    private router: Router,
    private updateService: UpdateService
  ) {}

  ngOnInit(): void {
    this.getNeeds();
    if (!this.loginService.getCurrentUser()) {
      this.router.navigate(['/login']);
    }
    if (this.isAdmin() !== true) {
      this.router.navigate(['/helper']);
    }
    this.updateService.setAdmin(true);
  }

  getNeeds(): void {
    this.needService.getNeeds().subscribe((needs) => (this.needs = needs));
  }

  createNeed(): void {
    const newNeed: Need = {
      id: this.id,
      name: this.name,
      cost: this.cost,
      priority: this.priority,
      description: this.description,
    };

    this.needService
      .addNeed(newNeed)
      .pipe(
        finalize(() => {
          this.updateService.notifyCupboardUpdate();
        })
      )
      .subscribe(() => {
        console.log('Need added successfully!');
        this.getNeeds();

        this.id = 0;
        this.name = '';
        this.cost = 0;
        this.priority = 0;
        this.description = '';
      });
  }

  removeNeed(): void {
    if (this.idRemove) {
      this.needService
        .deleteNeed(this.idRemove)
        .pipe(
          finalize(() => {
            this.updateService.notifyCupboardUpdate();
          })
        )
        .subscribe(() => {
          console.log(`Need with ID ${this.idRemove} removed.`);
          this.getNeeds();
          this.idRemove = 0;
        });
    }
  }

  editNeed(): void {
    const needToEdit = this.needs.find((need) => need.id === this.editId);

    if (!needToEdit) {
      console.error(`No need found with ID ${this.editId}`);
      return;
    }

    const updatedNeed: Need = {
      ...needToEdit,
      name: this.editName || needToEdit.name,
      cost: this.editCost || needToEdit.cost,
      priority: this.editPriority || needToEdit.priority,
      description: this.editDescription || needToEdit.description,
    };

    this.needService
      .updateNeed(updatedNeed)
      .pipe(
        finalize(() => {
          this.updateService.notifyCupboardUpdate();
        })
      )
      .subscribe(() => {
        console.log(`Need with ID ${this.editId} updated`);
        this.getNeeds();

        this.editId = 0;
        this.editName = '';
        this.editCost = 0;
        this.editPriority = 0;
        this.editDescription = '';
      });
  }

  isAdmin(): boolean {
    const isAdmin = this.loginService.getCurrentUser()?.isAdmin;
    return isAdmin ? isAdmin : false;
  }
}
