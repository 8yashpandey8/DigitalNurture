import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ChildComponent } from './child.component';

@Component({
  selector: 'app-binding-demo',
  standalone: true,
  imports: [FormsModule, ChildComponent],
  template: `
    <h2>Component Binding Demo</h2>
    
    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <h3>1. Interpolation & Property Binding</h3>
      <p>Title: {{ title }}</p>
      <button [disabled]="isBtnDisabled">Property Bound Button (Disabled)</button>
    </div>

    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <h3>2. Event Binding</h3>
      <button (click)="onClick()">Click Me</button>
      <p>Click count: {{ clickCount }}</p>
    </div>

    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <h3>3. Two-Way Data Binding</h3>
      <input [(ngModel)]="username" placeholder="Enter username">
      <p>Hello, {{ username }}!</p>
    </div>

    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <h3>4. Parent-Child (&#64;Input / &#64;Output)</h3>
      <app-child [childMessage]="parentMessage" (notifyParent)="onChildNotify($event)"></app-child>
      <p>Message from child: {{ messageFromChild }}</p>
    </div>
  `
})
export class BindingDemoComponent {
  title = 'Week 6 Binding Concepts';
  isBtnDisabled = true;
  clickCount = 0;
  username = 'Cognizant User';
  parentMessage = 'Hello from Parent Component!';
  messageFromChild = 'Waiting...';

  onClick() {
    this.clickCount++;
  }

  onChildNotify(msg: string) {
    this.messageFromChild = msg;
  }
}
