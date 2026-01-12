import { Component } from '@angular/core';
import { LoginService } from '../login.service';
import { Router } from '@angular/router';
import { HttpClient, HttpRequest } from '@angular/common/http';
@Component({
  selector: 'app-new-user',
  templateUrl: './new-user.component.html',
  styleUrl: './new-user.component.css'
})
export class NewUserComponent {
  username: string = '';
  password: string = '';
  isLoading: boolean = false; 
  errorMessage: string = '';

  constructor(private loginService: LoginService, private router: Router) {}

  onSubmit(): void {
    console.log('Create account form submitted');
    this.isLoading = true;
    this.errorMessage = '';

    this.loginService.createUser(this.username, this.password).subscribe(
      (success: boolean) => {
        this.isLoading = false;
        if (success) {
          console.log('User created successfully! Redirecting to login...');
          this.router.navigate(['/login']);
        } else {
          this.errorMessage = 'Failed to create user. Please try again.';
        }
      },
      (error) => {
        this.isLoading = false;
        console.error('Error creating user:', error);
        this.errorMessage = 'An error occurred. Please try again later.';
      }
    );
  }
  
}
