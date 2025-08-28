package net.daum.mf.login.ui.web;

import android.graphics.Bitmap;
import android.webkit.WebView;
import net.daum.mf.login.util.l;
import net.daum.mf.login.util.o;
import net.daum.mf.login.util.r;
import net.daum.mf.login.util.s;
import net.daum.mf.login.util.t;
import net.daum.mf.login.util.u;

public final class h extends p {
    public final DaumLoginMailCreationActivity a;

    public h(DaumLoginMailCreationActivity daumLoginMailCreationActivity0) {
        this.a = daumLoginMailCreationActivity0;
        super();
    }

    @Override  // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView0, String s, boolean z) {
        super.doUpdateVisitedHistory(webView0, s, z);
        DaumLoginMailCreationActivity daumLoginMailCreationActivity0 = this.a;
        f f0 = daumLoginMailCreationActivity0.r;
        boolean z1 = true;
        if(!n.isLoadingUiVisible(((m)DaumLoginMailCreationActivity.access$getViewModel(daumLoginMailCreationActivity0).getUiState().getValue()))) {
            WebView webView1 = daumLoginMailCreationActivity0.o;
            if(webView1 == null || !webView1.canGoBack()) {
                z1 = false;
            }
        }
        f0.setEnabled(z1);
    }

    @Override  // android.webkit.WebViewClient
    public void onPageFinished(WebView webView0, String s) {
        super.onPageFinished(webView0, s);
        DaumLoginMailCreationActivity daumLoginMailCreationActivity0 = this.a;
        f f0 = daumLoginMailCreationActivity0.r;
        boolean z = true;
        if(!n.isLoadingUiVisible(((m)DaumLoginMailCreationActivity.access$getViewModel(daumLoginMailCreationActivity0).getUiState().getValue()))) {
            WebView webView1 = daumLoginMailCreationActivity0.o;
            if(webView1 == null || !webView1.canGoBack()) {
                z = false;
            }
        }
        f0.setEnabled(z);
    }

    @Override  // android.webkit.WebViewClient
    public void onPageStarted(WebView webView0, String s, Bitmap bitmap0) {
        super.onPageStarted(webView0, s, bitmap0);
        DaumLoginMailCreationActivity daumLoginMailCreationActivity0 = this.a;
        f f0 = daumLoginMailCreationActivity0.r;
        boolean z = true;
        if(!n.isLoadingUiVisible(((m)DaumLoginMailCreationActivity.access$getViewModel(daumLoginMailCreationActivity0).getUiState().getValue()))) {
            WebView webView1 = daumLoginMailCreationActivity0.o;
            if(webView1 == null || !webView1.canGoBack()) {
                z = false;
            }
        }
        f0.setEnabled(z);
    }

    @Override  // net.daum.mf.login.ui.web.p
    @kotlin.f
    public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        u u0 = u.Companion.parse(s);
        DaumLoginMailCreationActivity daumLoginMailCreationActivity0 = this.a;
        if((((u0 instanceof r ? true : u0 instanceof s) ? true : u0 instanceof t) ? true : u0 instanceof net.daum.mf.login.util.h)) {
            daumLoginMailCreationActivity0.finish();
            return true;
        }
        if(u0 instanceof l) {
            DaumLoginMailCreationActivity.access$getViewModel(daumLoginMailCreationActivity0).onMailCreated(((l)u0));
            return true;
        }
        if(u0 instanceof o) {
            DaumLoginMailCreationActivity.access$getViewModel(daumLoginMailCreationActivity0).onWithDraw();
            return true;
        }
        return super.shouldOverrideUrlLoading(webView0, s);
    }
}

