import { Component } from '@angular/core';
import { LoginService } from '../login.service';
import { Router } from '@angular/router';
import { HttpClient, HttpRequest } from '@angular/common/http';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  username: string = '';
  password: string = '';
  isLoading: boolean = false; 
  errorMessage: string = '';

  constructor(private loginService: LoginService, private router: Router) {}

  onSubmit(): void {
    console.log('Login form submitted');
    this.isLoading = true;
    this.errorMessage = ''; 

    this.loginService.login(this.username, this.password).subscribe(
      success => {
        console.log('Login success:', success); 
        this.isLoading = false; 
        if (success) {
          if (this.loginService.getCurrentUser()?.isAdmin) {
            this.router.navigate(['/admin-k']);
          }
          else {
            this.router.navigate(['/helper']); 
          }
        } else {
          this.errorMessage = 'Invalid username or password.';
        }
      },
      error => {
        this.isLoading = false; 
        this.errorMessage = 'An error occurred. Please try again later.'; 
      }
    );
  }
  newUser(): void {
    this.router.navigate(['/new-user']);
  }
}


