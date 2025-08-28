package net.daum.mf.login.api;

import U7.p;
import android.net.Uri;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.r;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s;
import net.daum.mf.login.a;

public final class DaumLoginWebApi.performLogout.2.1.1.1 extends WebViewClient {
    public final s a;

    public DaumLoginWebApi.performLogout.2.1.1.1(s s0) {
        this.a = s0;
        super();
    }

    public final boolean a(String s) {
        Object object0;
        if(s != null && !T.isBlank(s)) {
            try {
                object0 = Result.constructor-impl(Uri.parse(s).getHost());
            }
            catch(Throwable throwable0) {
                object0 = Result.constructor-impl(r.createFailure(throwable0));
            }
            if(Result.isFailure-impl(object0)) {
                object0 = null;
            }
            String s1 = (String)object0;
            if(s1 == null) {
                s1 = "";
            }
            s s2 = this.a;
            if(s2.isActive() && new Regex("(?:(?:(?:alpha|sandbox|cbt)-)?m\\.|www\\.)?daum.net").matches(s1)) {
                s2.resumeWith(Boolean.TRUE);
                return true;
            }
        }
        return false;
    }

    @Override  // android.webkit.WebViewClient
    public void onReceivedError(WebView webView0, WebResourceRequest webResourceRequest0, WebResourceError webResourceError0) {
        super.onReceivedError(webView0, webResourceRequest0, webResourceError0);
        if(webResourceRequest0 != null && webResourceRequest0.isForMainFrame()) {
            s s0 = this.a;
            if(s0.isActive()) {
                s0.resumeWith(Boolean.FALSE);
            }
        }
    }

    @Override  // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView0, WebResourceRequest webResourceRequest0, WebResourceResponse webResourceResponse0) {
        super.onReceivedHttpError(webView0, webResourceRequest0, webResourceResponse0);
        if(webResourceRequest0 != null && webResourceRequest0.isForMainFrame()) {
            s s0 = this.a;
            if(s0.isActive()) {
                s0.resumeWith(Boolean.FALSE);
            }
        }
    }

    @Override  // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView0, WebResourceRequest webResourceRequest0) {
        l.launch$default(a.INSTANCE.getMain(), null, null, new p(webResourceRequest0, null) {
            final WebResourceRequest $request;
            int label;

            {
                DaumLoginWebApi.performLogout.2.1.1.1.this = daumLoginWebApi$performLogout$2$1$1$10;
                this.$request = webResourceRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.api.DaumLoginWebApi.performLogout.2.1.1.1.shouldInterceptRequest.1(DaumLoginWebApi.performLogout.2.1.1.1.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.api.DaumLoginWebApi.performLogout.2.1.1.1.shouldInterceptRequest.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                DaumLoginWebApi.performLogout.2.1.1.1 daumLoginWebApi$performLogout$2$1$1$10 = DaumLoginWebApi.performLogout.2.1.1.1.this;
                WebResourceRequest webResourceRequest0 = this.$request;
                if(webResourceRequest0 == null) {
                    s = null;
                }
                else {
                    Uri uri0 = webResourceRequest0.getUrl();
                    s = uri0 == null ? null : uri0.toString();
                }
                daumLoginWebApi$performLogout$2$1$1$10.a(s);
                return L.INSTANCE;
            }
        }, 3, null);
        return super.shouldInterceptRequest(webView0, webResourceRequest0);
    }

    // 去混淆评级： 低(20)
    @Override  // android.webkit.WebViewClient
    @f
    public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        return this.a(s) || super.shouldOverrideUrlLoading(webView0, s);
    }
}

