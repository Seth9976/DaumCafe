package Q1;

import P1.u;
import android.webkit.WebViewRenderProcess;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.WeakHashMap;
import ne.b;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

public final class e0 extends u {
    public final WebViewRendererBoundaryInterface a;
    public final WeakReference b;
    public static final WeakHashMap c;

    static {
        e0.c = new WeakHashMap();
    }

    public e0(WebViewRenderProcess webViewRenderProcess0) {
        super();
        this.b = new WeakReference(webViewRenderProcess0);
    }

    public e0(WebViewRendererBoundaryInterface webViewRendererBoundaryInterface0) {
        super();
        this.a = webViewRendererBoundaryInterface0;
    }

    public static e0 forFrameworkObject(WebViewRenderProcess webViewRenderProcess0) {
        WeakHashMap weakHashMap0 = e0.c;
        e0 e00 = (e0)weakHashMap0.get(webViewRenderProcess0);
        if(e00 != null) {
            return e00;
        }
        e0 e01 = new e0(webViewRenderProcess0);
        weakHashMap0.put(webViewRenderProcess0, e01);
        return e01;
    }

    public static e0 forInvocationHandler(InvocationHandler invocationHandler0) {
        WebViewRendererBoundaryInterface webViewRendererBoundaryInterface0 = (WebViewRendererBoundaryInterface)b.castToSuppLibClass(WebViewRendererBoundaryInterface.class, invocationHandler0);
        return (e0)webViewRendererBoundaryInterface0.getOrCreatePeer(new d0(webViewRendererBoundaryInterface0));
    }

    @Override  // P1.u
    public boolean terminate() {
        h h0 = S.WEB_VIEW_RENDERER_TERMINATE;
        if(h0.isSupportedByFramework()) {
            WebViewRenderProcess webViewRenderProcess0 = s.k(this.b.get());
            return webViewRenderProcess0 != null && t.terminate(webViewRenderProcess0);
        }
        if(!h0.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return this.a.terminate();
    }
}

