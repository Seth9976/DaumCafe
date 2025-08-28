package Q1;

import P1.v;
import android.annotation.SuppressLint;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

public final class b0 implements WebViewRendererClientBoundaryInterface {
    public final Executor a;
    public final v b;
    public static final String[] c;

    static {
        b0.c = new String[]{"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};
    }

    @SuppressLint({"LambdaLast"})
    public b0(Executor executor0, v v0) {
        super();
        this.a = executor0;
        this.b = v0;
    }

    @Override  // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return b0.c;
    }

    public v getWebViewRenderProcessClient() {
        return this.b;
    }

    @Override  // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererResponsive(WebView webView0, InvocationHandler invocationHandler0) {
        e0 e00 = e0.forInvocationHandler(invocationHandler0);
        v v0 = this.b;
        Executor executor0 = this.a;
        if(executor0 == null) {
            v0.onRenderProcessResponsive(webView0, e00);
            return;
        }
        executor0.execute(new a0(v0, webView0, e00));
    }

    @Override  // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererUnresponsive(WebView webView0, InvocationHandler invocationHandler0) {
        e0 e00 = e0.forInvocationHandler(invocationHandler0);
        v v0 = this.b;
        Executor executor0 = this.a;
        if(executor0 == null) {
            v0.onRenderProcessUnresponsive(webView0, e00);
            return;
        }
        executor0.execute(new Z(v0, webView0, e00));
    }
}

