import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { LoggerService } from './logger.service';

@Component({
  selector: 'app-di-demo',
  standalone: true,
  imports: [CommonModule],
  template: `
    <h2>Dependency Injection & Services</h2>
    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <p>The LoggerService is injected here. Click to log a message.</p>
      <button (click)="doLog()">Log an Action</button>
      
      <h4>Recent Logs (fetched from service):</h4>
      <ul>
        <li *ngFor="let log of getLogs()">{{ log }}</li>
      </ul>
    </div>
  `
})
export class DiDemoComponent {
  counter = 1;
  
  // Injecting the service via constructor
  constructor(private logger: LoggerService) {
    this.logger.log('DiDemoComponent initialized');
  }

  doLog() {
    this.logger.log('Action performed ' + this.counter++);
  }

  getLogs() {
    return this.logger.getLogs();
  }
}
