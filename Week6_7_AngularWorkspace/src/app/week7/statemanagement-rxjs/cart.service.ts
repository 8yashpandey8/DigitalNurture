import { Injectable } from '@angular/core';
import { BehaviorSubject, Observable } from 'rxjs';
import { map } from 'rxjs/operators';

export interface Product { id: number; name: string; price: number; }

@Injectable({
  providedIn: 'root'
})
export class CartService {
  // BehaviorSubject holds current state and emits to new subscribers immediately
  private cartSubject = new BehaviorSubject<Product[]>([]);
  
  // Expose as observable so components can't call .next() directly
  public cart$: Observable<Product[]> = this.cartSubject.asObservable();

  // RxJS operator 'map' to derive state
  public cartTotal$: Observable<number> = this.cart$.pipe(
    map(items => items.reduce((sum, item) => sum + item.price, 0))
  );

  public cartCount$: Observable<number> = this.cart$.pipe(
    map(items => items.length)
  );

  addToCart(product: Product) {
    const currentCart = this.cartSubject.getValue();
    this.cartSubject.next([...currentCart, product]);
  }

  clearCart() {
    this.cartSubject.next([]);
  }
}
