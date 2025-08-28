package net.daum.mf.login.api;

import O7.d;
import O7.f;
import U7.p;
import android.net.Uri;
import android.webkit.WebView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.s;

@d(c = "net.daum.mf.login.api.DaumLoginWebApi$performKakaoSsoTokenLogin$2$1", f = "DaumLoginWebApi.kt", i = {}, l = {0x101}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/Result;", "Lnet/daum/mf/login/model/DaumLoginResult;", "<anonymous>", "(Lkotlinx/coroutines/V;)Lkotlin/Result;"}, k = 3, mv = {1, 9, 0})
final class DaumLoginWebApi.performKakaoSsoTokenLogin.2.1 extends SuspendLambda implements p {
    final String $url;
    final WebView $webView;
    Object L$0;
    Object L$1;
    int label;

    public DaumLoginWebApi.performKakaoSsoTokenLogin.2.1(WebView webView0, String s, kotlin.coroutines.d d0) {
        this.$webView = webView0;
        this.$url = s;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DaumLoginWebApi.performKakaoSsoTokenLogin.2.1(this.$webView, this.$url, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DaumLoginWebApi.performKakaoSsoTokenLogin.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.L$0 = this.$webView;
                this.L$1 = this.$url;
                this.label = 1;
                s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                s0.initCancellability();
                DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1 daumLoginWebApi$performKakaoSsoTokenLogin$2$1$1$10 = new DaumLoginWebApi.performKakaoSsoTokenLogin.2.1.1.1(s0);
                this.$webView.setWebViewClient(daumLoginWebApi$performKakaoSsoTokenLogin$2$1$1$10);
                String s1 = Uri.parse(this.$url).buildUpon().appendQueryParameter("platform", "android").toString();
                this.$webView.loadUrl(s1);
                object0 = s0.getResult();
                if(object0 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(this);
                }
                return object0 == object1 ? object1 : object0;
            }
            case 1: {
                String s2 = (String)this.L$1;
                WebView webView0 = (WebView)this.L$0;
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

