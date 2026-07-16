import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule, FormGroup, FormControl, Validators } from '@angular/forms';

@Component({
  selector: 'app-forms-demo',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule],
  template: `
    <h2>Forms Demo</h2>

    <div style="display: flex; gap: 20px;">
      <!-- Template-Driven Form -->
      <div style="border: 1px solid #ccc; padding: 10px; flex: 1;">
        <h3>Template-Driven Form (Login)</h3>
        <form #loginForm="ngForm" (ngSubmit)="onTemplateSubmit(loginForm.value)">
          <div style="margin-bottom: 10px;">
            <label>Username: </label>
            <input type="text" name="username" ngModel required #uname="ngModel">
            <span *ngIf="uname.invalid && uname.touched" style="color:red">Required</span>
          </div>
          <div style="margin-bottom: 10px;">
            <label>Password: </label>
            <input type="password" name="password" ngModel required minlength="6" #pwd="ngModel">
            <span *ngIf="pwd.errors?.['required'] && pwd.touched" style="color:red">Required. </span>
            <span *ngIf="pwd.errors?.['minlength'] && pwd.touched" style="color:red">Min 6 chars.</span>
          </div>
          <button type="submit" [disabled]="loginForm.invalid">Login</button>
        </form>
        <p>Submitted: {{ templateResult | json }}</p>
      </div>

      <!-- Reactive Form -->
      <div style="border: 1px solid #ccc; padding: 10px; flex: 1;">
        <h3>Reactive Form (Registration)</h3>
        <form [formGroup]="registerForm" (ngSubmit)="onReactiveSubmit()">
          <div style="margin-bottom: 10px;">
            <label>Email: </label>
            <input type="email" formControlName="email">
            <span *ngIf="registerForm.get('email')?.invalid && registerForm.get('email')?.touched" style="color:red">Valid email required</span>
          </div>
          <div style="margin-bottom: 10px;">
            <label>Age: </label>
            <input type="number" formControlName="age">
            <span *ngIf="registerForm.get('age')?.invalid && registerForm.get('age')?.touched" style="color:red">Must be 18+</span>
          </div>
          <button type="submit" [disabled]="registerForm.invalid">Register</button>
        </form>
        <p>Submitted: {{ reactiveResult | json }}</p>
      </div>
    </div>
  `
})
export class FormsDemoComponent {
  templateResult: any = null;
  reactiveResult: any = null;

  registerForm = new FormGroup({
    email: new FormControl('', [Validators.required, Validators.email]),
    age: new FormControl('', [Validators.required, Validators.min(18)])
  });

  onTemplateSubmit(data: any) {
    this.templateResult = data;
  }

  onReactiveSubmit() {
    if (this.registerForm.valid) {
      this.reactiveResult = this.registerForm.value;
      this.registerForm.reset();
    }
  }
}
