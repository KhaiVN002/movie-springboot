import {
    HttpEvent,
    HttpHandler,
    HttpInterceptor,
    HttpRequest
} from "@angular/common/http";
import { Injectable, Injector } from "@angular/core";
import { AuthenticationService } from "../services/authentication/authentication.service";
import { Observable } from "rxjs";

@Injectable()
export class AuthenticationInterceptor implements HttpInterceptor {

    constructor(private injector: Injector) { }

    intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {

        // ❌ Bỏ qua auth endpoints
        const isAuthReq = req.url.includes('/auth');

        if (isAuthReq) {
            return next.handle(req);
        }

        const authService = this.injector.get(AuthenticationService);
        const accessToken = authService.getAccessToken();

        // 👉 chỉ gắn token nếu tồn tại
        if (accessToken && accessToken.trim() !== '') {
            const authReq = req.clone({
                setHeaders: {
                    Authorization: `Bearer ${accessToken}`
                }
            });

            return next.handle(authReq);
        }

        return next.handle(req);
    }
}