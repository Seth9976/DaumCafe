package net.daum.android.cafe.activity.webbrowser;

import Ib.y;
import Td.b;
import android.view.Window;
import android.webkit.WebView;
import kotlin.jvm.internal.A;

public final class j extends b {
    public final boolean b;
    public final WebBrowserActivity c;

    public j(WebBrowserActivity webBrowserActivity0) {
        this.c = webBrowserActivity0;
        super();
        this.b = true;
    }

    @Override  // Td.b
    public boolean getAllowExternalJsAlert() {
        return this.b;
    }

    @Override  // Td.e
    public Window getWindowForFullscreen() {
        return this.c.getWindow();
    }

    @Override  // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView0) {
        A.checkNotNullParameter(webView0, "window");
        super.onCloseWindow(webView0);
        this.c.finish();
    }

    @Override  // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView0, int v) {
        y y0 = this.c.r;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            y0 = null;
        }
        y0.cafeWebContentView.setWebViewLoadingProgress(v);
    }
}

