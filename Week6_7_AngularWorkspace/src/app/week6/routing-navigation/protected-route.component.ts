import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-protected-route',
  standalone: true,
  template: `
    <h2>Protected Route</h2>
    <div style="border: 1px solid green; padding: 10px; margin-bottom: 10px; background-color: #e8f5e9;">
      <h3>You made it past the AuthGuard!</h3>
      <p>Route Parameter (ID): <strong>{{ routeId }}</strong></p>
    </div>
  `
})
export class ProtectedRouteComponent implements OnInit {
  routeId: string | null = '';

  constructor(private route: ActivatedRoute) {}

  ngOnInit() {
    // Read route parameter
    this.routeId = this.route.snapshot.paramMap.get('id');
  }
}
