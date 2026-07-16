import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DataService } from './data.service';

@Component({
  selector: 'app-http-demo',
  standalone: true,
  imports: [CommonModule],
  template: `
    <h2>HttpClient & Interceptors</h2>
    <div style="border: 1px solid #ccc; padding: 10px;">
      <p>Check browser console to see the Interceptor logs adding the Auth header.</p>
      
      <button (click)="fetchUsers()">Fetch Users (GET)</button>
      <button (click)="createUser()">Create User (POST)</button>
      
      <div *ngIf="loading">Loading...</div>
      
      <ul *ngIf="users.length > 0">
        <li *ngFor="let u of users">{{ u.name }} ({{ u.email }})</li>
      </ul>

      <div *ngIf="createdUser" style="color: green; margin-top: 10px;">
        Successfully created: {{ createdUser | json }}
      </div>
    </div>
  `
})
export class HttpDemoComponent implements OnInit {
  users: any[] = [];
  loading = false;
  createdUser: any = null;

  constructor(private dataService: DataService) {}

  ngOnInit() {}

  fetchUsers() {
    this.loading = true;
    this.dataService.getUsers().subscribe({
      next: (data) => {
        this.users = data.slice(0, 5); // display top 5
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  createUser() {
    const newUser = { name: 'John Doe', email: 'john@example.com' };
    this.dataService.addUser(newUser).subscribe({
      next: (res) => this.createdUser = res,
      error: (err) => console.error(err)
    });
  }
}
