import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class NeedsLogService {

  private baseUrl = 'http://localhost:8080/NeedsLog'; // Backend URL

  constructor(private http: HttpClient) {}

  // GET all log messages
  getLogs(): Observable<string[]> {
    return this.http.get<string[]>(this.baseUrl); // No change here
  }

  // POST a new log message (single string)
  addLog(message: string): Observable<string> {
    return this.http.post<string>(this.baseUrl, message); // Directly send message, no object wrapping
  }
}
