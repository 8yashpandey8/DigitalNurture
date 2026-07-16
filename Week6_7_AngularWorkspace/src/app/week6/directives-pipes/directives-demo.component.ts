import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HighlightDirective } from './highlight.directive';
import { ReverseStrPipe } from './reverse-str.pipe';

@Component({
  selector: 'app-directives-demo',
  standalone: true,
  imports: [CommonModule, HighlightDirective, ReverseStrPipe],
  template: `
    <h2>Directives & Pipes Demo</h2>

    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <h3>1. Structural Directives (*ngIf, *ngFor)</h3>
      <button (click)="showList = !showList">Toggle List</button>
      
      <ul *ngIf="showList">
        <li *ngFor="let item of items; let i = index">
          {{ i + 1 }}. {{ item }}
        </li>
      </ul>
      <p *ngIf="!showList">List is hidden.</p>
    </div>

    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <h3>2. Custom Attribute Directive</h3>
      <p appHighlight>Hover over this text to see the custom HighlightDirective in action!</p>
    </div>

    <div style="border: 1px solid #ccc; padding: 10px; margin-bottom: 10px;">
      <h3>3. Built-in and Custom Pipes</h3>
      <p>Original Date: {{ today }}</p>
      <p>Formatted Date (built-in date pipe): <strong>{{ today | date:'fullDate' }}</strong></p>
      <p>Uppercase (built-in): <strong>{{ 'hello world' | uppercase }}</strong></p>
      <p>Custom Pipe (ReverseStrPipe): 'Angular' => <strong>{{ 'Angular' | reverseStr }}</strong></p>
    </div>
  `
})
export class DirectivesDemoComponent {
  showList = true;
  items = ['Spring Boot', 'Angular', 'AWS', 'Docker'];
  today = new Date();
}
