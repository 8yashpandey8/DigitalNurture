import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CartService, Product } from './cart.service';

@Component({
  selector: 'app-rxjs-demo',
  standalone: true,
  imports: [CommonModule],
  template: `
    <h2>RxJS State Management Demo (BehaviorSubject)</h2>
    
    <div style="display: flex; gap: 20px;">
      <!-- Product List -->
      <div style="border: 1px solid #ccc; padding: 10px; flex: 1;">
        <h3>Products</h3>
        <div *ngFor="let p of availableProducts" style="margin-bottom: 5px;">
          {{ p.name }} - $\{{ p.price }}
          <button (click)="buy(p)">Add to Cart</button>
        </div>
      </div>

      <!-- Shopping Cart (Reacts to State Changes) -->
      <div style="border: 1px solid blue; padding: 10px; flex: 1; background-color: #f8f9ff;">
        <h3>Cart Status (Async Pipe)</h3>
        
        <!-- Async pipe automatically subscribes and unsubscribes -->
        <p>Items in cart: <strong>{{ cartService.cartCount$ | async }}</strong></p>
        <p>Total: <strong>$\{{ cartService.cartTotal$ | async }}</strong></p>
        
        <ul>
          <li *ngFor="let item of cartService.cart$ | async">
            {{ item.name }}
          </li>
        </ul>
        
        <button (click)="cartService.clearCart()">Clear Cart</button>
      </div>
    </div>
  `
})
export class RxjsDemoComponent {
  availableProducts: Product[] = [
    { id: 1, name: 'Angular Course', price: 99 },
    { id: 2, name: 'Spring Boot Guide', price: 149 },
    { id: 3, name: 'AWS Masterclass', price: 199 }
  ];

  // Inject public service so template can bind to observables directly
  constructor(public cartService: CartService) {}

  buy(p: Product) {
    this.cartService.addToCart(p);
  }
}
