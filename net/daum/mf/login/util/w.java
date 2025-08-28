package net.daum.mf.login.util;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.text.N;

public final class w extends WebViewClient {
    public final Ref.BooleanRef a;
    public final WebView b;

    public w(Ref.BooleanRef ref$BooleanRef0, WebView webView0) {
        this.a = ref$BooleanRef0;
        this.b = webView0;
        super();
    }

    @Override  // android.webkit.WebViewClient
    public void onPageFinished(WebView webView0, String s) {
        Ref.BooleanRef ref$BooleanRef0 = this.a;
        if(ref$BooleanRef0.element && N.equals(s, "about:blank", true)) {
            this.b.destroy();
            ref$BooleanRef0.element = false;
        }
    }
}

