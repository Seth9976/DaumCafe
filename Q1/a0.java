package Q1;

import P1.v;
import android.webkit.WebView;

public final class a0 implements Runnable {
    public final v b;
    public final WebView c;
    public final e0 d;

    public a0(v v0, WebView webView0, e0 e00) {
        super();
        this.b = v0;
        this.c = webView0;
        this.d = e00;
    }

    @Override
    public void run() {
        this.b.onRenderProcessResponsive(this.c, this.d);
    }
}

