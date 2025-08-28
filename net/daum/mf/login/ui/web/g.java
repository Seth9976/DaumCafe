package net.daum.mf.login.ui.web;

import android.webkit.WebView;
import androidx.activity.result.f;
import kotlin.jvm.internal.A;

public final class g extends DaumLoginWebChromeClient {
    public final WebView c;
    public final DaumLoginMailCreationActivity d;

    public g(WebView webView0, DaumLoginMailCreationActivity daumLoginMailCreationActivity0, f f0) {
        this.c = webView0;
        this.d = daumLoginMailCreationActivity0;
        super(f0);
    }

    @Override  // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView0) {
        if(A.areEqual(this.c, webView0)) {
            this.d.finish();
        }
    }
}

