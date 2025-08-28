package Q1;

import P1.v;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;

public final class c0 extends WebViewRenderProcessClient {
    public final v a;

    public c0(v v0) {
        super();
        this.a = v0;
    }

    public v getFrameworkRenderProcessClient() {
        return this.a;
    }

    @Override  // android.webkit.WebViewRenderProcessClient
    public void onRenderProcessResponsive(WebView webView0, WebViewRenderProcess webViewRenderProcess0) {
        e0 e00 = e0.forFrameworkObject(webViewRenderProcess0);
        this.a.onRenderProcessResponsive(webView0, e00);
    }

    @Override  // android.webkit.WebViewRenderProcessClient
    public void onRenderProcessUnresponsive(WebView webView0, WebViewRenderProcess webViewRenderProcess0) {
        e0 e00 = e0.forFrameworkObject(webViewRenderProcess0);
        this.a.onRenderProcessUnresponsive(webView0, e00);
    }
}

