package net.daum.mf.login.util;

import android.webkit.WebView;
import androidx.lifecycle.F;
import androidx.lifecycle.i;
import kotlin.jvm.internal.A;
import l.w;

public final class a implements i {
    public Boolean b;
    public final w c;

    public a(w w0) {
        super();
        this.c = w0;
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        i.super.onCreate(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        i.super.onDestroy(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        A.checkNotNullParameter(f0, "owner");
        if(!A.areEqual(this.b, Boolean.TRUE)) {
            return;
        }
        this.b = Boolean.FALSE;
        WebView webView0 = new WebView(this.c);
        webView0.pauseTimers();
        DaumLoginWebViewUtils.INSTANCE.dispose(webView0);
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        A.checkNotNullParameter(f0, "owner");
        if(A.areEqual(this.b, Boolean.TRUE)) {
            return;
        }
        this.b = Boolean.TRUE;
        WebView webView0 = new WebView(this.c);
        webView0.resumeTimers();
        DaumLoginWebViewUtils.INSTANCE.dispose(webView0);
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        i.super.onStart(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        i.super.onStop(f0);
    }
}

