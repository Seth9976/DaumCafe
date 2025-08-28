package U8;

import Td.b;
import android.content.Context;
import android.os.Message;
import android.view.Window;
import android.webkit.WebView.HitTestResult;
import android.webkit.WebView.WebViewTransport;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.k;

public final class h extends b {
    public final j b;

    public h(j j0) {
        this.b = j0;
        super();
    }

    @Override  // Td.e
    public Window getWindowForFullscreen() {
        Context context0 = this.b.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        ComponentActivity componentActivity0 = k.scanForActivity(context0);
        return componentActivity0 == null ? null : componentActivity0.getWindow();
    }

    @Override  // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView0, boolean z, boolean z1, Message message0) {
        A.checkNotNullParameter(webView0, "view");
        A.checkNotNullParameter(message0, "resultMsg");
        WebView.HitTestResult webView$HitTestResult0 = webView0.getHitTestResult();
        A.checkNotNullExpressionValue(webView$HitTestResult0, "getHitTestResult(...)");
        String s = webView$HitTestResult0.getExtra();
        if(s != null && s.length() != 0) {
            int v = webView$HitTestResult0.getType();
            j j0 = this.b;
            if(v == 7) {
                return j.access$doUrlAction(j0, s);
            }
            if(webView$HitTestResult0.getType() == 8) {
                Context context0 = webView0.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                WebView webView1 = new WebView(context0.getApplicationContext());
                webView1.setWebViewClient(new g(j0));
                Object object0 = message0.obj;
                A.checkNotNull(object0, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
                ((WebView.WebViewTransport)object0).setWebView(webView1);
                message0.sendToTarget();
                return true;
            }
        }
        return false;
    }

    @Override  // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView0, int v) {
        this.b.setWebViewLoadingProgress(v);
    }
}

