package Q1;

import android.webkit.CookieManager;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import java.lang.reflect.InvocationHandler;
import ne.b;
import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

public final class f0 {
    public final WebkitToCompatConverterBoundaryInterface a;

    public f0(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface0) {
        super();
        this.a = webkitToCompatConverterBoundaryInterface0;
    }

    public w convertCookieManager(CookieManager cookieManager0) {
        InvocationHandler invocationHandler0 = this.a.convertCookieManager(cookieManager0);
        return new w(((WebViewCookieManagerBoundaryInterface)b.castToSuppLibClass(WebViewCookieManagerBoundaryInterface.class, invocationHandler0)));
    }

    public SafeBrowsingResponse convertSafeBrowsingResponse(InvocationHandler invocationHandler0) {
        return (SafeBrowsingResponse)this.a.convertSafeBrowsingResponse(invocationHandler0);
    }

    public InvocationHandler convertSafeBrowsingResponse(SafeBrowsingResponse safeBrowsingResponse0) {
        return this.a.convertSafeBrowsingResponse(safeBrowsingResponse0);
    }

    public ServiceWorkerWebSettings convertServiceWorkerSettings(InvocationHandler invocationHandler0) {
        return (ServiceWorkerWebSettings)this.a.convertServiceWorkerSettings(invocationHandler0);
    }

    public InvocationHandler convertServiceWorkerSettings(ServiceWorkerWebSettings serviceWorkerWebSettings0) {
        return this.a.convertServiceWorkerSettings(serviceWorkerWebSettings0);
    }

    public O convertSettings(WebSettings webSettings0) {
        InvocationHandler invocationHandler0 = this.a.convertSettings(webSettings0);
        return new O(((WebSettingsBoundaryInterface)b.castToSuppLibClass(WebSettingsBoundaryInterface.class, invocationHandler0)));
    }

    public WebMessagePort convertWebMessagePort(InvocationHandler invocationHandler0) {
        return (WebMessagePort)this.a.convertWebMessagePort(invocationHandler0);
    }

    public InvocationHandler convertWebMessagePort(WebMessagePort webMessagePort0) {
        return this.a.convertWebMessagePort(webMessagePort0);
    }

    public WebResourceError convertWebResourceError(InvocationHandler invocationHandler0) {
        return (WebResourceError)this.a.convertWebResourceError(invocationHandler0);
    }

    public InvocationHandler convertWebResourceError(WebResourceError webResourceError0) {
        return this.a.convertWebResourceError(webResourceError0);
    }

    public N convertWebResourceRequest(WebResourceRequest webResourceRequest0) {
        InvocationHandler invocationHandler0 = this.a.convertWebResourceRequest(webResourceRequest0);
        return new N(((WebResourceRequestBoundaryInterface)b.castToSuppLibClass(WebResourceRequestBoundaryInterface.class, invocationHandler0)));
    }
}

