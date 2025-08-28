package net.daum.mf.login.api;

import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.Result;
import kotlin.f;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s;
import net.daum.mf.login.a;
import net.daum.mf.login.model.DaumLoginSdkException;
import net.daum.mf.login.util.u;

public final class b extends WebViewClient {
    public final DaumLoginWebApi a;
    public final long b;
    public final s c;

    public b(DaumLoginWebApi daumLoginWebApi0, long v, s s0) {
        this.a = daumLoginWebApi0;
        this.b = v;
        this.c = s0;
        super();
    }

    public final boolean a(String s) {
        if(s != null && !T.isBlank(s) && u.Companion.isSsoTokenLoginUrl(s)) {
            l.launch$default(a.INSTANCE.getMain(), null, null, new DaumLoginWebApi.performSsoLogin.2.1.1.1.performNewKakaoSsoTokenLogin.1(this.a, s, this.b, this.c, null), 3, null);
            return true;
        }
        return false;
    }

    @Override  // android.webkit.WebViewClient
    public void onReceivedError(WebView webView0, WebResourceRequest webResourceRequest0, WebResourceError webResourceError0) {
        super.onReceivedError(webView0, webResourceRequest0, webResourceError0);
        if(webResourceRequest0 != null && webResourceRequest0.isForMainFrame()) {
            CharSequence charSequence0 = null;
            s s0 = this.c;
            if(s0.isActive()) {
                Integer integer0 = webResourceError0 == null ? null : webResourceError0.getErrorCode();
                if(webResourceError0 != null) {
                    charSequence0 = webResourceError0.getDescription();
                }
                s0.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(new DaumLoginSdkException(null, integer0 + " - " + charSequence0, null, 5, null))))));
            }
        }
    }

    @Override  // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView0, WebResourceRequest webResourceRequest0, WebResourceResponse webResourceResponse0) {
        super.onReceivedHttpError(webView0, webResourceRequest0, webResourceResponse0);
        if(webResourceRequest0 != null && webResourceRequest0.isForMainFrame()) {
            String s = null;
            s s1 = this.c;
            if(s1.isActive()) {
                Integer integer0 = webResourceResponse0 == null ? null : webResourceResponse0.getStatusCode();
                if(webResourceResponse0 != null) {
                    s = webResourceResponse0.getReasonPhrase();
                }
                s1.resumeWith(Result.constructor-impl(Result.box-impl(Result.constructor-impl(r.createFailure(new DaumLoginSdkException(null, integer0 + " - " + s, null, 5, null))))));
            }
        }
    }

    @Override  // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView0, WebResourceRequest webResourceRequest0) {
        String s;
        if(webResourceRequest0 == null) {
            s = null;
        }
        else {
            Uri uri0 = webResourceRequest0.getUrl();
            s = uri0 == null ? null : uri0.toString();
        }
        this.a(s);
        return super.shouldInterceptRequest(webView0, webResourceRequest0);
    }

    // 去混淆评级： 低(20)
    @Override  // android.webkit.WebViewClient
    @f
    public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        return this.a(s) || super.shouldOverrideUrlLoading(webView0, s);
    }
}

