package net.daum.android.cafe.widget.webview;

import Sd.a;
import Sd.b;
import Sd.c;
import Sd.d;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 02\u00020\u0001:\u0004-./0B#\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tB\u001B\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\b\u0010\u000BJ\b\u0010!\u001A\u00020\"H\u0002J\u0010\u0010#\u001A\u00020\"2\u0006\u0010$\u001A\u00020\u001CH\u0002J(\u0010%\u001A\u00020\"2\u0006\u0010&\u001A\u00020\u00072\u0006\u0010\'\u001A\u00020\u00072\u0006\u0010(\u001A\u00020\u00072\u0006\u0010)\u001A\u00020\u0007H\u0014J\u0010\u0010*\u001A\u00020\u001C2\u0006\u0010+\u001A\u00020,H\u0016R\u001C\u0010\f\u001A\u0004\u0018\u00010\rX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u001C\u0010\u0012\u001A\u0004\u0018\u00010\u0013X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001A\u0004\u0018\u00010\u0019X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R$\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001B\u001A\u00020\u001C@FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001D\u0010\u001E\"\u0004\b\u001F\u0010 ¨\u00061"}, d2 = {"Lnet/daum/android/cafe/widget/webview/CafeWebView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "onScrollChangedCallback", "Lnet/daum/android/cafe/widget/webview/CafeWebView$OnWebViewScrollChangedCallback;", "getOnScrollChangedCallback", "()Lnet/daum/android/cafe/widget/webview/CafeWebView$OnWebViewScrollChangedCallback;", "setOnScrollChangedCallback", "(Lnet/daum/android/cafe/widget/webview/CafeWebView$OnWebViewScrollChangedCallback;)V", "onTouchUpCallback", "Lnet/daum/android/cafe/widget/webview/CafeWebView$OnTouchUpCallback;", "getOnTouchUpCallback", "()Lnet/daum/android/cafe/widget/webview/CafeWebView$OnTouchUpCallback;", "setOnTouchUpCallback", "(Lnet/daum/android/cafe/widget/webview/CafeWebView$OnTouchUpCallback;)V", "doubleTapDetector", "Landroid/view/GestureDetector;", "currentScale", "value", "", "isPinchZoomEnabled", "()Z", "setPinchZoomEnabled", "(Z)V", "init", "", "onSetZoomEnabled", "enabled", "onScrollChanged", "l", "t", "oldl", "oldt", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "DoubleTapDetector", "OnWebViewScrollChangedCallback", "OnTouchUpCallback", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class CafeWebView extends WebView {
    public static final int $stable;
    public static final a Companion;
    public d b;
    public c c;
    public GestureDetector d;
    public int e;
    public boolean f;

    static {
        CafeWebView.Companion = new a(null);
        CafeWebView.$stable = 8;
    }

    public CafeWebView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super(context0);
        this.a();
    }

    public CafeWebView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
        this.a();
    }

    public CafeWebView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.a();
    }

    public final void a() {
        this.setBackgroundColor(this.getContext().getColor(Q0.bg_1_white));
        this.d = new GestureDetector(this.getContext(), new b(this));
        WebSettings webSettings0 = this.getSettings();
        webSettings0.setJavaScriptEnabled(true);
        webSettings0.setAllowFileAccess(true);
        webSettings0.setMixedContentMode(0);
        webSettings0.setCacheMode(-1);
        webSettings0.setLoadWithOverviewMode(true);
        webSettings0.setUseWideViewPort(true);
        webSettings0.setDomStorageEnabled(true);
        webSettings0.setDisplayZoomControls(false);
    }

    public static final int access$getCurrentScale$p(CafeWebView cafeWebView0) {
        return cafeWebView0.e;
    }

    public static final void access$setCurrentScale$p(CafeWebView cafeWebView0, int v) {
        cafeWebView0.e = v;
    }

    public final d getOnScrollChangedCallback() {
        return this.b;
    }

    public final c getOnTouchUpCallback() {
        return this.c;
    }

    public final boolean isPinchZoomEnabled() {
        return this.f;
    }

    @Override  // android.webkit.WebView
    public final void onScrollChanged(int v, int v1, int v2, int v3) {
        super.onScrollChanged(v, v1, v2, v3);
        d d0 = this.b;
        if(d0 != null) {
            ((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d)d0).onScroll(v1, v3);
        }
    }

    @Override  // android.webkit.WebView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        A.checkNotNullParameter(motionEvent0, "event");
        GestureDetector gestureDetector0 = this.d;
        if(gestureDetector0 != null) {
            gestureDetector0.onTouchEvent(motionEvent0);
        }
        if(1 == motionEvent0.getAction()) {
            c c0 = this.c;
            if(c0 != null) {
                c0.onTouchUp(motionEvent0);
            }
        }
        return super.onTouchEvent(motionEvent0);
    }

    public final void setOnScrollChangedCallback(d d0) {
        this.b = d0;
    }

    public final void setOnTouchUpCallback(c c0) {
        this.c = c0;
    }

    public final void setPinchZoomEnabled(boolean z) {
        this.f = z;
        if(z) {
            WebSettings webSettings0 = this.getSettings();
            webSettings0.setSupportZoom(true);
            webSettings0.setBuiltInZoomControls(true);
            return;
        }
        WebSettings webSettings1 = this.getSettings();
        webSettings1.setSupportZoom(false);
        webSettings1.setBuiltInZoomControls(false);
    }
}

