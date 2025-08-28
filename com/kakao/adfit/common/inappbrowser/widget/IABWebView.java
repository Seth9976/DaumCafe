package com.kakao.adfit.common.inappbrowser.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebSettings.RenderPriority;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.kakao.adfit.n.i;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@SuppressLint({"SetJavaScriptEnabled"})
@Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/adfit/common/inappbrowser/widget/IABWebView;", "Landroid/webkit/WebView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class IABWebView extends WebView {
    public IABWebView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public IABWebView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public IABWebView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        WebSettings webSettings0 = this.getSettings();
        webSettings0.setUserAgentString(i.a(this));
        webSettings0.setSaveFormData(true);
        webSettings0.setJavaScriptEnabled(true);
        webSettings0.setJavaScriptCanOpenWindowsAutomatically(true);
        webSettings0.setDomStorageEnabled(true);
        webSettings0.setCacheMode(-1);
        webSettings0.setTextZoom(100);
        webSettings0.setRenderPriority(WebSettings.RenderPriority.HIGH);
        webSettings0.setLoadWithOverviewMode(true);
        webSettings0.setUseWideViewPort(true);
        webSettings0.setSupportMultipleWindows(false);
        webSettings0.setMixedContentMode(0);
        webSettings0.setBuiltInZoomControls(false);
        webSettings0.setDisplayZoomControls(false);
        webSettings0.setEnableSmoothTransition(true);
        webSettings0.setAllowContentAccess(false);
        webSettings0.setPluginState(WebSettings.PluginState.ON);
    }

    public IABWebView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }
}

