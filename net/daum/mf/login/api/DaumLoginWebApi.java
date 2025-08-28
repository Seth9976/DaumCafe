package net.daum.mf.login.api;

import O7.f;
import U7.p;
import android.app.Application;
import android.os.SystemClock;
import android.webkit.WebView;
import java.util.Map;
import kotlin.L;
import kotlin.Result;
import kotlin.collections.F0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;
import net.daum.mf.login.model.DaumLoginPhase;
import net.daum.mf.login.model.DaumLoginSdkExceptionKt;
import net.daum.mf.login.util.DaumLoginWebViewUtils;
import net.daum.mf.login.util.u;

public final class DaumLoginWebApi {
    public static final a Companion;
    public final Application a;
    public final DaumLoginPhase b;

    static {
        DaumLoginWebApi.Companion = new a(null);
    }

    public DaumLoginWebApi(Application application0, DaumLoginPhase daumLoginPhase0) {
        A.checkNotNullParameter(application0, "application");
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        super();
        this.a = application0;
        this.b = daumLoginPhase0;
    }

    public DaumLoginWebApi(Application application0, DaumLoginPhase daumLoginPhase0, int v, s s0) {
        if((v & 2) != 0) {
            daumLoginPhase0 = DaumLoginPhase.PRODUCTION;
        }
        this(application0, daumLoginPhase0);
    }

    public static final Object access$performKakaoSsoTokenLogin-0E7RQCE(DaumLoginWebApi daumLoginWebApi0, String s, long v, d d0) {
        Object object3;
        WebView webView1;
        Object object2;
        DaumLoginWebApi.performKakaoSsoTokenLogin.1 daumLoginWebApi$performKakaoSsoTokenLogin$10;
        daumLoginWebApi0.getClass();
        if(d0 instanceof DaumLoginWebApi.performKakaoSsoTokenLogin.1) {
            daumLoginWebApi$performKakaoSsoTokenLogin$10 = (DaumLoginWebApi.performKakaoSsoTokenLogin.1)d0;
            int v1 = daumLoginWebApi$performKakaoSsoTokenLogin$10.label;
            if((v1 & 0x80000000) == 0) {
                daumLoginWebApi$performKakaoSsoTokenLogin$10 = new DaumLoginWebApi.performKakaoSsoTokenLogin.1(daumLoginWebApi0, d0);
            }
            else {
                daumLoginWebApi$performKakaoSsoTokenLogin$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            daumLoginWebApi$performKakaoSsoTokenLogin$10 = new DaumLoginWebApi.performKakaoSsoTokenLogin.1(daumLoginWebApi0, d0);
        }
        Object object0 = daumLoginWebApi$performKakaoSsoTokenLogin$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(daumLoginWebApi$performKakaoSsoTokenLogin$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                WebView webView0 = new WebView(daumLoginWebApi0.a);
                DaumLoginWebViewUtils.INSTANCE.init(webView0);
                try {
                    DaumLoginWebApi.performKakaoSsoTokenLogin.2.1 daumLoginWebApi$performKakaoSsoTokenLogin$2$10 = new DaumLoginWebApi.performKakaoSsoTokenLogin.2.1(webView0, s, null);
                    daumLoginWebApi$performKakaoSsoTokenLogin$10.L$0 = webView0;
                    daumLoginWebApi$performKakaoSsoTokenLogin$10.label = 1;
                    object2 = TimeoutKt.withTimeout(v, daumLoginWebApi$performKakaoSsoTokenLogin$2$10, daumLoginWebApi$performKakaoSsoTokenLogin$10);
                }
                catch(Throwable throwable0) {
                    webView1 = webView0;
                    break;
                }
                if(object2 != object1) {
                    object0 = object2;
                    webView1 = webView0;
                    object3 = Result.constructor-impl(Result.box-impl(((Result)object0).unbox-impl()));
                    goto label_36;
                }
                return object1;
            }
            case 1: {
                webView1 = (WebView)daumLoginWebApi$performKakaoSsoTokenLogin$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object3 = Result.constructor-impl(Result.box-impl(((Result)object0).unbox-impl()));
                    goto label_36;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object3 = Result.constructor-impl(r.createFailure(throwable0));
    label_36:
        Throwable throwable1 = Result.exceptionOrNull-impl(object3);
        if(throwable1 != null) {
            object3 = Result.box-impl(Result.constructor-impl(r.createFailure(DaumLoginSdkExceptionKt.toDaumLoginSdkException(throwable1))));
        }
        ((Result)object3).unbox-impl();
        DaumLoginWebViewUtils.INSTANCE.dispose(webView1);
        return ((Result)object3).unbox-impl();
    }

    public final Object performLogout(d d0) {
        Object object3;
        Throwable throwable1;
        WebView webView1;
        Object object2;
        net.daum.mf.login.api.DaumLoginWebApi.performLogout.1 daumLoginWebApi$performLogout$10;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginWebApi.performLogout.1) {
            daumLoginWebApi$performLogout$10 = (net.daum.mf.login.api.DaumLoginWebApi.performLogout.1)d0;
            int v = daumLoginWebApi$performLogout$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginWebApi$performLogout$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginWebApi.this = daumLoginWebApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginWebApi.this.performLogout(this);
                    }
                };
            }
            else {
                daumLoginWebApi$performLogout$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginWebApi$performLogout$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginWebApi.this = daumLoginWebApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginWebApi.this.performLogout(this);
                }
            };
        }
        Object object0 = daumLoginWebApi$performLogout$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(daumLoginWebApi$performLogout$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                WebView webView0 = new WebView(this.a);
                DaumLoginWebViewUtils.INSTANCE.init(webView0);
                try {
                    net.daum.mf.login.api.DaumLoginWebApi.performLogout.2.1 daumLoginWebApi$performLogout$2$10 = new p(this, null) {
                        final DaumLoginWebApi $this_runCatching;
                        final WebView $webView;
                        Object L$0;
                        Object L$1;
                        int label;

                        {
                            this.$webView = webView0;
                            this.$this_runCatching = daumLoginWebApi0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.mf.login.api.DaumLoginWebApi.performLogout.2.1(this.$webView, this.$this_runCatching, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.mf.login.api.DaumLoginWebApi.performLogout.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.L$0 = this.$webView;
                                    this.L$1 = this.$this_runCatching;
                                    this.label = 1;
                                    kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                                    s0.initCancellability();
                                    DaumLoginWebApi.performLogout.2.1.1.1 daumLoginWebApi$performLogout$2$1$1$10 = new DaumLoginWebApi.performLogout.2.1.1.1(s0);
                                    this.$webView.setWebViewClient(daumLoginWebApi$performLogout$2$1$1$10);
                                    String s1 = u.Companion.getLogoutUrl(this.$this_runCatching.b);
                                    this.$webView.loadUrl(s1);
                                    object0 = s0.getResult();
                                    if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                                        f.probeCoroutineSuspended(this);
                                    }
                                    return object0 == object1 ? object1 : object0;
                                }
                                case 1: {
                                    DaumLoginWebApi daumLoginWebApi0 = (DaumLoginWebApi)this.L$1;
                                    WebView webView0 = (WebView)this.L$0;
                                    r.throwOnFailure(object0);
                                    return object0;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    daumLoginWebApi$performLogout$10.L$0 = webView0;
                    daumLoginWebApi$performLogout$10.label = 1;
                    object2 = TimeoutKt.withTimeout(10000L, daumLoginWebApi$performLogout$2$10, daumLoginWebApi$performLogout$10);
                }
                catch(Throwable throwable0) {
                    webView1 = webView0;
                    throwable1 = throwable0;
                    break;
                }
                if(object2 == object1) {
                    return object1;
                }
                webView1 = webView0;
                object0 = object2;
                object3 = Result.constructor-impl(O7.a.boxBoolean(((Boolean)object0).booleanValue()));
                goto label_36;
            }
            case 1: {
                webView1 = (WebView)daumLoginWebApi$performLogout$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object3 = Result.constructor-impl(O7.a.boxBoolean(((Boolean)object0).booleanValue()));
                    goto label_36;
                }
                catch(Throwable throwable1) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object3 = Result.constructor-impl(r.createFailure(throwable1));
    label_36:
        Boolean boolean0 = O7.a.boxBoolean(false);
        if(Result.isFailure-impl(object3)) {
            object3 = boolean0;
        }
        ((Boolean)object3).getClass();
        DaumLoginWebViewUtils.INSTANCE.dispose(webView1);
        return object3;
    }

    public final Object performSsoLogin-gIAlu-s(String s, d d0) {
        Object object3;
        WebView webView1;
        Throwable throwable1;
        Object object2;
        net.daum.mf.login.api.DaumLoginWebApi.performSsoLogin.1 daumLoginWebApi$performSsoLogin$10;
        if(d0 instanceof net.daum.mf.login.api.DaumLoginWebApi.performSsoLogin.1) {
            daumLoginWebApi$performSsoLogin$10 = (net.daum.mf.login.api.DaumLoginWebApi.performSsoLogin.1)d0;
            int v = daumLoginWebApi$performSsoLogin$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginWebApi$performSsoLogin$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginWebApi.this = daumLoginWebApi0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        Object object1 = DaumLoginWebApi.this.performSsoLogin-gIAlu-s(null, this);
                        return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                    }
                };
            }
            else {
                daumLoginWebApi$performSsoLogin$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginWebApi$performSsoLogin$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginWebApi.this = daumLoginWebApi0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    Object object1 = DaumLoginWebApi.this.performSsoLogin-gIAlu-s(null, this);
                    return object1 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object1 : Result.box-impl(object1);
                }
            };
        }
        Object object0 = daumLoginWebApi$performSsoLogin$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(daumLoginWebApi$performSsoLogin$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                WebView webView0 = new WebView(this.a);
                DaumLoginWebViewUtils.INSTANCE.init(webView0);
                try {
                    net.daum.mf.login.api.DaumLoginWebApi.performSsoLogin.2.1 daumLoginWebApi$performSsoLogin$2$10 = new p(this, s, null) {
                        final String $accessToken;
                        final DaumLoginWebApi $this_runCatching;
                        final WebView $webView;
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        int label;

                        {
                            this.$webView = webView0;
                            this.$this_runCatching = daumLoginWebApi0;
                            this.$accessToken = s;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.mf.login.api.DaumLoginWebApi.performSsoLogin.2.1(this.$webView, this.$this_runCatching, this.$accessToken, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.mf.login.api.DaumLoginWebApi.performSsoLogin.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.L$0 = this.$webView;
                                    this.L$1 = this.$this_runCatching;
                                    this.L$2 = this.$accessToken;
                                    this.label = 1;
                                    kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                                    s0.initCancellability();
                                    long v = SystemClock.elapsedRealtime();
                                    b b0 = new b(this.$this_runCatching, v, s0);
                                    this.$webView.setWebViewClient(b0);
                                    String s1 = u.Companion.getSsoLoginUrl(this.$this_runCatching.b);
                                    Map map0 = F0.mapOf(t.to("access-token", this.$accessToken));
                                    this.$webView.loadUrl(s1, map0);
                                    object0 = s0.getResult();
                                    if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                                        f.probeCoroutineSuspended(this);
                                    }
                                    return object0 == object1 ? object1 : object0;
                                }
                                case 1: {
                                    String s2 = (String)this.L$2;
                                    DaumLoginWebApi daumLoginWebApi0 = (DaumLoginWebApi)this.L$1;
                                    WebView webView0 = (WebView)this.L$0;
                                    r.throwOnFailure(object0);
                                    return object0;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    daumLoginWebApi$performSsoLogin$10.L$0 = webView0;
                    daumLoginWebApi$performSsoLogin$10.label = 1;
                    object2 = TimeoutKt.withTimeout(10000L, daumLoginWebApi$performSsoLogin$2$10, daumLoginWebApi$performSsoLogin$10);
                }
                catch(Throwable throwable0) {
                    throwable1 = throwable0;
                    webView1 = webView0;
                    break;
                }
                if(object2 == object1) {
                    return object1;
                }
                object0 = object2;
                webView1 = webView0;
                object3 = Result.constructor-impl(Result.box-impl(((Result)object0).unbox-impl()));
                goto label_36;
            }
            case 1: {
                webView1 = (WebView)daumLoginWebApi$performSsoLogin$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object3 = Result.constructor-impl(Result.box-impl(((Result)object0).unbox-impl()));
                    goto label_36;
                }
                catch(Throwable throwable1) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object3 = Result.constructor-impl(r.createFailure(throwable1));
    label_36:
        Throwable throwable2 = Result.exceptionOrNull-impl(object3);
        if(throwable2 != null) {
            object3 = Result.box-impl(Result.constructor-impl(r.createFailure(DaumLoginSdkExceptionKt.toDaumLoginSdkException(throwable2))));
        }
        ((Result)object3).unbox-impl();
        DaumLoginWebViewUtils.INSTANCE.dispose(webView1);
        return ((Result)object3).unbox-impl();
    }
}

