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
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s;
import net.daum.mf.login.a;
import net.daum.mf.login.model.DaumLoginSdkException;
import net.daum.mf.login.util.n;

public final class DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1 extends WebViewClient {
    public final s a;

    public DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1(s s0) {
        this.a = s0;
        super();
    }

    public final boolean a(String s) {
        if(s != null && !T.isBlank(s)) {
            s s1 = this.a;
            if(s1.isActive()) {
                n n0 = n.Companion.parse(s);
                Result result0 = n0 == null ? null : Result.box-impl(n0.getResult-d1pmJ48());
                if(result0 != null) {
                    s1.resumeWith(result0);
                }
                return true;
            }
        }
        return false;
    }

    @Override  // android.webkit.WebViewClient
    public void onReceivedError(WebView webView0, WebResourceRequest webResourceRequest0, WebResourceError webResourceError0) {
        super.onReceivedError(webView0, webResourceRequest0, webResourceError0);
        if(webResourceRequest0 != null && webResourceRequest0.isForMainFrame()) {
            CharSequence charSequence0 = null;
            s s0 = this.a;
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
            s s1 = this.a;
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
        l.launch$default(a.INSTANCE.getMain(), null, null, new p(webResourceRequest0, null) {
            final WebResourceRequest $request;
            int label;

            {
                DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1.this = daumLoginWebApi$performKakaoSsoTokenLogin$2$1$1$10;
                this.$request = webResourceRequest0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.api.DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1.shouldInterceptRequest.1(DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.api.DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1.shouldInterceptRequest.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1 daumLoginWebApi$performKakaoSsoTokenLogin$2$1$1$10 = DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1.this;
                WebResourceRequest webResourceRequest0 = this.$request;
                if(webResourceRequest0 == null) {
                    s = null;
                }
                else {
                    Uri uri0 = webResourceRequest0.getUrl();
                    s = uri0 == null ? null : uri0.toString();
                }
                daumLoginWebApi$performKakaoSsoTokenLogin$2$1$1$10.a(s);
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

