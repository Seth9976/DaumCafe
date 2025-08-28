package net.daum.mf.login.model;

import android.webkit.WebView;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.T;
import net.daum.mf.login.util.f;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000B\u001A\u00020\n2\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\u0014\u0010\t\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000B\u0010\fR\u0016\u0010\u0003\u001A\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000E"}, d2 = {"Lnet/daum/mf/login/model/DefaultDaumLoginWebCallback;", "Lnet/daum/mf/login/model/DaumLoginWebCallback;", "Landroid/webkit/WebView;", "view", "<init>", "(Landroid/webkit/WebView;)V", "", "url", "", "headers", "Lkotlin/L;", "onLoginSuccess", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/webkit/WebView;", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DefaultDaumLoginWebCallback implements DaumLoginWebCallback {
    private final WebView view;

    public DefaultDaumLoginWebCallback(WebView webView0) {
        super();
        this.view = webView0;
    }

    @Override  // net.daum.mf.login.model.DaumLoginWebCallback
    public void onGlueResult(GlueType daumLoginWebCallback$GlueType0, boolean z) {
        DefaultImpls.onGlueResult(this, daumLoginWebCallback$GlueType0, z);
    }

    @Override  // net.daum.mf.login.model.DaumLoginWebCallback
    public void onLoginSuccess(String s, Map map0) {
        if(s == null || T.isBlank(s)) {
            f.INSTANCE.reloadWeb(this.view);
        }
        else if(map0 != null && !map0.isEmpty()) {
            WebView webView0 = this.view;
            if(webView0 != null) {
                webView0.loadUrl(s, map0);
            }
        }
        else {
            WebView webView1 = this.view;
            if(webView1 != null) {
                webView1.loadUrl(s);
            }
        }
    }

    @Override  // net.daum.mf.login.model.DaumLoginWebCallback
    public void onLoginUiCancel() {
    }
}

