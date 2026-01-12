import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { lastValueFrom, Observable, of } from 'rxjs';
import { map, catchError, tap, finalize } from 'rxjs/operators';
import { User } from './user';
import { Router } from '@angular/router';
import { MessageService } from './message.service';
import { UpdateService } from './update.service';

@Injectable({
  providedIn: 'root',
})
export class LoginService {
  private apiUrl = 'http://localhost:8080/users'; // Spring Boot backend URL

  constructor(
    private http: HttpClient,
  ) {}

  login(username: string, password: string): Observable<boolean> {
    const user = { Username: username, Password: password }; // Adjust because the backend is case sensitive :(
    console.log('Sending login request:', user);
    return this.http.post<User>(`${this.apiUrl}/login`, user).pipe(
      map((response) => {
        console.log('Login response:', response);
        if (response) {
          localStorage.setItem('currentUser', JSON.stringify(response));
          return true;
        } else {
          return false;
        }
      }),
      catchError((error) => {
        console.error('Login error:', error);
        return of(false);
      })
    );
  }

  // Method to check if a user is logged in
  isLoggedIn(): boolean {
    return !!localStorage.getItem('currentUser');
  }

  // Method to log out the user
  logout(): void {
    localStorage.removeItem('currentUser');
  }

  // Method to get the current user
  getCurrentUser(): User | null {
    const user = localStorage.getItem('currentUser');
    return user ? JSON.parse(user) : null;
  }

  getUsername(): string{
    //@ts-ignore
    return this.getCurrentUser() ? this.getCurrentUser().Username : "unable to fetch username";
  }

  httpOptions = {
    headers: new HttpHeaders({ 'Content-Type': 'application/json' }),
  };

  /*getBasket(): Map<Number,Number> {
    // @ts-ignore
    return new Map(Object.entries(this.getCurrentUser().basket));
  }*/

  getBasket(): Observable<Map<Number, Number>> {
    return (
      this.http
        //@ts-ignore
        .get<Map<Number, Number>>(`${this.apiUrl}/${this.getCurrentUser()?.Username}/Basket`)
        .pipe(
          catchError(
            this.handleError<Map<Number, Number>>('getBasket', new Map())
          )
        )
    );
  }

  private handleError<T>(operation = 'operation', result?: T) {
    return (error: any): Observable<T> => {
      // TODO: send the error to remote logging infrastructure
      console.error(error); // log to console instead
      // Let the app keep running by returning an empty result.
      return of(result as T);
    };
  }

  //method to add items to a users basket
  addToBasket(
    id: number,
    quantity: number,
    callback: Function = () => {}
  ): Observable<User> {
    // @ts-ignore
    const user = this.getCurrentUser()?.Username;
    const isAdmin = this.getCurrentUser()?.isAdmin;
    if (isAdmin) {
      throw new Error('Cannot add to basket as admin');
    }
    const requestBody = { [id]: quantity }; // Use the need_id as the key
    return this.http
      .post<User>(
        `${this.apiUrl}/${user}/Basket/add`,
        requestBody,
        this.httpOptions
      )
      .pipe(finalize(callback()));
  }

  removeFromBasket(
    id: number,
    quantity: number,
    callback: Function = () => {}
  ): Observable<User> {
    // @ts-ignore
    const user = this.getCurrentUser()?.Username;
    const requestBody = { [id]: quantity }; // Use the need_id as the key
    return this.http
      .post<User>(
        `${this.apiUrl}/${user}/Basket/remove`,
        requestBody,
        this.httpOptions
      )
      .pipe(finalize(callback()));
  }

  checkout(callback: Function = () => {}): Observable<User> {
    // @ts-ignore
    const user = this.getCurrentUser()?.Username;
    return this.http
      .post<User>(`${this.apiUrl}/${user}/Basket/clear`, this.httpOptions)
      .pipe(finalize(callback()));
  }
  
  createUser(username: string, password: string): Observable<boolean> {
    const user = { Username: username, Password: password, isAdmin: false };
    console.log('Sending create user request:', user);

    return this.http.post<User>(`${this.apiUrl}`, user, this.httpOptions).pipe(
      map((response) => {
        console.log('Create user response:', response);
        return response !== null; // Ensure response is valid
      }),
      catchError((error) => {
        console.error('Create user error:', error);
        return of(false); // Return false on failure
      })
    );
  }
}
