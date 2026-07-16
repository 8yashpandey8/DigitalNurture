import { Component } from '@angular/core';
import { RouterOutlet, RouterLink } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, RouterLink],
  template: `
    <div style="padding: 20px; font-family: sans-serif;">
      <h1>Digital Nurture 5.0 - Angular Exercises</h1>
      <nav style="margin-bottom: 20px; border-bottom: 1px solid #ccc; padding-bottom: 10px;">
        <a routerLink="/week6/components" style="margin-right: 15px;">W6: Components</a>
        <a routerLink="/week6/directives" style="margin-right: 15px;">W6: Directives & Pipes</a>
        <a routerLink="/week6/forms" style="margin-right: 15px;">W6: Forms</a>
        <a routerLink="/week6/di" style="margin-right: 15px;">W6: DI & Services</a>
        <a routerLink="/week6/protected/123" style="margin-right: 15px;">W6: Routing Guard</a>
        <a routerLink="/week7/http" style="margin-right: 15px;">W7: HTTP Client</a>
        <a routerLink="/week7/rxjs" style="margin-right: 15px;">W7: RxJS State</a>
      </nav>
      <router-outlet></router-outlet>
    </div>
  `
})
export class AppComponent {
  title = 'dn5-angular';
}
