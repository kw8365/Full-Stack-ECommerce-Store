// basket.service.ts
import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class UpdateService {
  private basketUpdates = new BehaviorSubject<void>(undefined);
  private cupboardUpdates = new BehaviorSubject<void>(undefined);
  private adminId = new BehaviorSubject<boolean>(false);
  private progressUpdates = new BehaviorSubject<void>(undefined);
  
  // Observable that components can subscribe to
  basketUpdated$ = this.basketUpdates.asObservable();
  cupboardUpdated$ = this.cupboardUpdates.asObservable();
  adminId$ = this.adminId.asObservable();
  progressUpdated$ = this.progressUpdates.asObservable();

  // Call this when basket changes
  notifyBasketUpdate() {
    this.basketUpdates.next();
  }

  notifyCupboardUpdate() {
    this.cupboardUpdates.next();
  }

  setAdmin(bool: boolean){
    this.adminId.next(bool);
  }

  getAdmin(): boolean{
    return this.adminId.getValue();
  }

  notifyProgressUpdate() {
    this.progressUpdates.next();
  }

}