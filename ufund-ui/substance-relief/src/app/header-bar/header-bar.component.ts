import { Component, ElementRef } from '@angular/core';
import { LoginService } from '../login.service';
import { OnInit } from '@angular/core';
import { Router } from '@angular/router';

@Component({
  selector: 'app-header-bar',
  templateUrl: './header-bar.component.html',
  styleUrl: './header-bar.component.css',
})
export class HeaderBarComponent implements OnInit{
  title = 'Addiction Recovery UFund';
  showDropdown = false;
  username = 'Username';

  constructor(public loginService: LoginService, private router: Router, private _eref: ElementRef) {}
  
  ngOnInit(): void {
      
  }

  onLogout(): void {
    this.loginService.logout();
    this.router.navigate(['/login']);
  }

  toggleDropdown(): void {
    this.showDropdown = !this.showDropdown;
  }

  onClickOutside(event: Event): void {
    if (!(event.target as HTMLElement).closest('.user-container')) {
      this.showDropdown = false;
    }
  }
}
