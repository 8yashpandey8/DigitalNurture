import { Component } from '@angular/core';
import { MathService } from './math.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-math',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="math-container">
      <h2>Math Calculator</h2>
      <input type="number" [(ngModel)]="num1" placeholder="Number 1">
      <input type="number" [(ngModel)]="num2" placeholder="Number 2">
      <button (click)="calculateSum()">Add</button>
      <button (click)="calculateDiff()">Subtract</button>
      <p *ngIf="result !== null" class="result">Result: {{ result }}</p>
    </div>
  `
})
export class MathComponent {
  num1: number = 0;
  num2: number = 0;
  result: number | null = null;

  constructor(private mathService: MathService) {}

  calculateSum() {
    this.result = this.mathService.add(this.num1, this.num2);
  }

  calculateDiff() {
    this.result = this.mathService.subtract(this.num1, this.num2);
  }
}
