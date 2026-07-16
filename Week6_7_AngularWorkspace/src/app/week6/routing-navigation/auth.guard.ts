import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot, Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {
  
  constructor(private router: Router) {}

  canActivate(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): boolean {
    // Mock authentication check
    const isAuthenticated = confirm('AuthGuard: Are you logged in? (Click OK for Yes, Cancel for No)');
    
    if (isAuthenticated) {
      return true;
    } else {
      alert('Access Denied. Routing back to home.');
      this.router.navigate(['/']);
      return false;
    }
  }
}
