import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  // Clone request and add Auth header
  const authReq = req.clone({
    setHeaders: {
      Authorization: 'Bearer mock-jwt-token-12345'
    }
  });
  console.log('Interceptor added Authorization header to request:', req.url);
  return next(authReq);
};
