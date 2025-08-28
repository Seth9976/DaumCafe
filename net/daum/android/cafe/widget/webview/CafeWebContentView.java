package net.daum.android.cafe.widget.webview;

import Bd.g;
import G1.p;
import Ib.f3;
import Pc.a;
import Sd.e;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\u0004\b\b\u0010\tJ\b\u0010.\u001A\u00020/H\u0017J\u0010\u00100\u001A\u00020/2\u0006\u00101\u001A\u00020\u0011H\u0002J*\u00102\u001A\u00020/2\u0006\u00103\u001A\u00020\u00132\u0006\u00104\u001A\u00020\u00132\b\u00105\u001A\u0004\u0018\u00010\u00132\b\u00106\u001A\u0004\u0018\u00010\u0013J\u0006\u00107\u001A\u00020/J\u0006\u00108\u001A\u00020/J\u0006\u00109\u001A\u00020/J\u000E\u0010:\u001A\u00020/2\u0006\u0010;\u001A\u00020<J\u000E\u0010=\u001A\u00020/2\u0006\u0010>\u001A\u00020?J\u0006\u0010@\u001A\u00020\u0011J\u000E\u0010A\u001A\u00020/2\u0006\u0010B\u001A\u00020\u0013J\u000E\u0010C\u001A\u00020/2\u0006\u0010\u0012\u001A\u00020\u0013J\u0006\u0010D\u001A\u00020\u0011J\u0006\u0010E\u001A\u00020/J\u0006\u0010F\u001A\u00020/J\u0006\u0010G\u001A\u00020/J\u0018\u0010H\u001A\u00020/2\u0006\u0010I\u001A\u00020J2\u0006\u0010K\u001A\u00020\u0013H\u0007J\u000E\u0010L\u001A\u00020/2\u0006\u0010M\u001A\u00020\u0007J\u000E\u0010N\u001A\u00020/2\u0006\u0010O\u001A\u00020\u0007J\u0014\u0010P\u001A\u00020/2\f\u0010Q\u001A\b\u0012\u0004\u0012\u00020/0RR\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\f\u001A\u00020\r8F\u00A2\u0006\u0006\u001A\u0004\b\u000E\u0010\u000FR\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001A\u0004\u0018\u00010\u00138F\u00A2\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001A\u00020\u00178F\u00A2\u0006\u0006\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001A\u001A\u00020\u00078F\u00A2\u0006\u0006\u001A\u0004\b\u001B\u0010\u001CR(\u0010\u001F\u001A\u0004\u0018\u00010\u001E2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E@FX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010%\u001A\u0004\u0018\u00010$2\b\u0010\u001D\u001A\u0004\u0018\u00010$@FX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R$\u0010*\u001A\u00020\u00112\u0006\u0010\u001D\u001A\u00020\u0011@FX\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b*\u0010+\"\u0004\b,\u0010-\u00A8\u0006S"}, d2 = {"Lnet/daum/android/cafe/widget/webview/CafeWebContentView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ViewCafeWebContentBinding;", "webView", "Lnet/daum/android/cafe/widget/webview/CafeWebView;", "getWebView", "()Lnet/daum/android/cafe/widget/webview/CafeWebView;", "isWebViewInit", "", "url", "", "getUrl", "()Ljava/lang/String;", "settings", "Landroid/webkit/WebSettings;", "getSettings", "()Landroid/webkit/WebSettings;", "webScrollPosition", "getWebScrollPosition", "()I", "value", "Landroid/webkit/WebViewClient;", "webViewClient", "getWebViewClient", "()Landroid/webkit/WebViewClient;", "setWebViewClient", "(Landroid/webkit/WebViewClient;)V", "Landroid/webkit/WebChromeClient;", "webChromeClient", "getWebChromeClient", "()Landroid/webkit/WebChromeClient;", "setWebChromeClient", "(Landroid/webkit/WebChromeClient;)V", "isPinchZoomEnabled", "()Z", "setPinchZoomEnabled", "(Z)V", "initWebView", "", "onSetZoomEnabled", "enabled", "loadDataWithBaseURL", "browserBaseUrl", "htmlArticleContent", "mimeType", "encoding", "resumeWebView", "pauseWebView", "destroyWebView", "setParentSwipeRefreshLayout", "swipeRefreshLayout", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "removeView", "pullDownView", "Lnet/daum/android/cafe/widget/webview/PullDownRefreshWebViewWrapper;", "consumeBackPress", "loadScript", "scriptString", "loadUrl", "canGoBack", "goBack", "goForward", "reload", "addJavascriptInterface", "bridge", "", "interfaceName", "setWebViewLoadingProgress", "progress", "scrollWebContentTo", "scroll", "setOnTouchUpListener", "action", "Lkotlin/Function0;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public class CafeWebContentView extends RelativeLayout {
    public static final int $stable = 8;
    public final f3 b;
    public boolean c;
    public WebViewClient d;
    public WebChromeClient e;
    public boolean f;

    public CafeWebContentView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CafeWebContentView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CafeWebContentView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        f3 f30 = f3.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(f30, "inflate(...)");
        this.b = f30;
        this.initWebView();
    }

    public CafeWebContentView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @SuppressLint({"JavascriptInterface"})
    public final void addJavascriptInterface(Object object0, String s) {
        A.checkNotNullParameter(object0, "bridge");
        A.checkNotNullParameter(s, "interfaceName");
        this.getWebView().addJavascriptInterface(object0, s);
    }

    public final boolean canGoBack() {
        return this.getWebView().canGoBack();
    }

    public final boolean consumeBackPress() {
        if(this.canGoBack()) {
            this.goBack();
            return true;
        }
        return false;
    }

    public final void destroyWebView() {
        this.getWebView().destroy();
    }

    public final WebSettings getSettings() {
        WebSettings webSettings0 = this.getWebView().getSettings();
        A.checkNotNullExpressionValue(webSettings0, "getSettings(...)");
        return webSettings0;
    }

    public final String getUrl() {
        return this.getWebView().getUrl();
    }

    public final WebChromeClient getWebChromeClient() {
        return this.e;
    }

    public final int getWebScrollPosition() {
        return this.getWebView().getScrollY();
    }

    public final CafeWebView getWebView() {
        A.checkNotNullExpressionValue(this.b.wvWebView, "wvWebView");
        return this.b.wvWebView;
    }

    public final WebViewClient getWebViewClient() {
        return this.d;
    }

    public final void goBack() {
        this.getWebView().goBack();
    }

    public final void goForward() {
        this.getWebView().goForward();
    }

    public void initWebView() {
        this.c = true;
    }

    public final boolean isPinchZoomEnabled() {
        return this.f;
    }

    public final void loadDataWithBaseURL(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "browserBaseUrl");
        A.checkNotNullParameter(s1, "htmlArticleContent");
        if(!this.c) {
            throw new RuntimeException("webview not init");
        }
        this.getWebView().loadDataWithBaseURL(s, s1, s2, s3, null);
    }

    public final void loadScript(String s) {
        A.checkNotNullParameter(s, "scriptString");
        this.getWebView().evaluateJavascript(s, null);
    }

    public final void loadUrl(String s) {
        A.checkNotNullParameter(s, "url");
        if(a.INSTANCE.isValidScheme(s)) {
            this.getWebView().loadUrl(s);
        }
    }

    public final void pauseWebView() {
        this.getWebView().pauseTimers();
        this.getWebView().onPause();
    }

    public final void reload() {
        this.getWebView().reload();
    }

    public final void removeView(e e0) {
        A.checkNotNullParameter(e0, "pullDownView");
        e0.removeView(this);
        this.removeView(this.getWebView());
        this.getWebView().destroy();
        this.getWebView().removeAllViews();
    }

    public final void resumeWebView() {
        this.getWebView().onResume();
        this.getWebView().resumeTimers();
    }

    public final void scrollWebContentTo(int v) {
        this.getWebView().scrollTo(0, v);
    }

    public final void setOnTouchUpListener(U7.a a0) {
        A.checkNotNullParameter(a0, "action");
        this.getWebView().setOnTouchUpCallback(new O8.e(a0));
    }

    public final void setParentSwipeRefreshLayout(p p0) {
        A.checkNotNullParameter(p0, "swipeRefreshLayout");
        if(this.getParent() != p0) {
            p0.addView(this);
        }
        p0.setOnChildScrollUpCallback(new g(this, 6));
    }

    public final void setPinchZoomEnabled(boolean z) {
        this.f = z;
        this.getWebView().setPinchZoomEnabled(z);
    }

    public final void setWebChromeClient(WebChromeClient webChromeClient0) {
        this.e = webChromeClient0;
        this.getWebView().setWebChromeClient(webChromeClient0);
    }

    public final void setWebViewClient(WebViewClient webViewClient0) {
        this.d = webViewClient0;
        if(webViewClient0 != null) {
            this.getWebView().setWebViewClient(webViewClient0);
        }
    }

    public final void setWebViewLoadingProgress(int v) {
        this.b.pbContentLoading.setProgress(v);
        this.b.pbContentLoading.setVisibility((v < 0 || v >= 100 ? 8 : 0));
    }
}

