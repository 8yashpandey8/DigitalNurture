import { Routes } from '@angular/router';
import { BindingDemoComponent } from './week6/angular-components/binding-demo.component';
import { DirectivesDemoComponent } from './week6/directives-pipes/directives-demo.component';
import { FormsDemoComponent } from './week6/angular-forms/forms-demo.component';
import { DiDemoComponent } from './week6/di-services/di-demo.component';
import { AuthGuard } from './week6/routing-navigation/auth.guard';
import { ProtectedRouteComponent } from './week6/routing-navigation/protected-route.component';
import { HttpDemoComponent } from './week7/httpclient-apis/http-demo.component';
import { RxjsDemoComponent } from './week7/statemanagement-rxjs/rxjs-demo.component';

export const routes: Routes = [
  { path: 'week6/components', component: BindingDemoComponent },
  { path: 'week6/directives', component: DirectivesDemoComponent },
  { path: 'week6/forms', component: FormsDemoComponent },
  { path: 'week6/di', component: DiDemoComponent },
  { path: 'week6/protected/:id', component: ProtectedRouteComponent, canActivate: [AuthGuard] },
  { path: 'week7/http', component: HttpDemoComponent },
  { path: 'week7/rxjs', component: RxjsDemoComponent },
  { path: '', redirectTo: '/week6/components', pathMatch: 'full' }
];
