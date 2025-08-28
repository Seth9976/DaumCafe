package Q1;

import P1.v;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.util.concurrent.Executor;

public abstract class t {
    @Deprecated
    public static int getForceDark(WebSettings webSettings0) {
        return webSettings0.getForceDark();
    }

    public static WebViewRenderProcess getWebViewRenderProcess(WebView webView0) {
        return webView0.getWebViewRenderProcess();
    }

    public static WebViewRenderProcessClient getWebViewRenderProcessClient(WebView webView0) {
        return webView0.getWebViewRenderProcessClient();
    }

    @Deprecated
    public static void setForceDark(WebSettings webSettings0, int v) {
        webSettings0.setForceDark(v);
    }

    public static void setWebViewRenderProcessClient(WebView webView0, v v0) {
        webView0.setWebViewRenderProcessClient((v0 == null ? null : new c0(v0)));
    }

    public static void setWebViewRenderProcessClient(WebView webView0, Executor executor0, v v0) {
        webView0.setWebViewRenderProcessClient(executor0, (v0 == null ? null : new c0(v0)));
    }

    public static boolean terminate(WebViewRenderProcess webViewRenderProcess0) {
        return webViewRenderProcess0.terminate();
    }
}

