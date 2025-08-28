package net.daum.mf.login;

import U7.p;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.webkit.CookieManager;
import android.webkit.WebView;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.SdkIdentifier.Companion;
import com.kakao.sdk.common.model.SdkIdentifier;
import com.kakao.sdk.common.model.ServerHosts;
import com.kakao.sdk.partner.model.KakaoPhase;
import com.kakao.sdk.partner.model.SdkIdentifierKt;
import com.kakao.sdk.partner.model.ServerHostsKt;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.t;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import net.daum.mf.login.api.DaumLoginKakaoApi;
import net.daum.mf.login.api.DaumLoginWebApi;
import net.daum.mf.login.data.account.DaumLoginAccountRepository;
import net.daum.mf.login.data.login.DaumLoginRepository;
import net.daum.mf.login.data.login.a;
import net.daum.mf.login.model.DaumLoginPhase;
import net.daum.mf.login.model.DaumLoginPhaseExtKt;
import net.daum.mf.login.model.DaumLoginState.Result.Login;
import net.daum.mf.login.model.DaumLoginState.Result;
import net.daum.mf.login.model.DaumLoginState;
import net.daum.mf.login.model.DaumLoginStateKt;
import net.daum.mf.login.model.DaumLoginWebCallback;
import net.daum.mf.login.model.DefaultDaumLoginWebCallback;
import net.daum.mf.login.ui.DaumLoginBridgeActivity;
import net.daum.mf.login.util.c;
import net.daum.mf.login.util.f;
import net.daum.mf.login.util.q;
import net.daum.mf.login.util.u;

public final class DaumLoginSdk {
    public static final DaumLoginSdk INSTANCE;
    public static boolean a;

    static {
        DaumLoginSdk.INSTANCE = new DaumLoginSdk();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Object awaitLoginResult(d d0) {
        return j.first(a.INSTANCE.getLoginStateFlow(), new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.mf.login.DaumLoginSdk.awaitLoginResult.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((DaumLoginState)object0), ((d)object1));
            }

            public final Object invoke(DaumLoginState daumLoginState0, d d0) {
                return ((net.daum.mf.login.DaumLoginSdk.awaitLoginResult.2)this.create(daumLoginState0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(((DaumLoginState)this.L$0) instanceof Result);
            }
        }, d0);
    }

    public final String getDaumLoginCookieString() {
        return c.INSTANCE.getDaumLoginCookieString();
    }

    public final e0 getExceptionStateFlow() {
        return a.INSTANCE.getExceptionStateFlow();
    }

    public final Object getKakaoAccessToken(d d0) {
        Object object3;
        net.daum.mf.login.DaumLoginSdk.getKakaoAccessToken.1 daumLoginSdk$getKakaoAccessToken$10;
        if(d0 instanceof net.daum.mf.login.DaumLoginSdk.getKakaoAccessToken.1) {
            daumLoginSdk$getKakaoAccessToken$10 = (net.daum.mf.login.DaumLoginSdk.getKakaoAccessToken.1)d0;
            int v = daumLoginSdk$getKakaoAccessToken$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginSdk$getKakaoAccessToken$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        DaumLoginSdk.this = daumLoginSdk0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginSdk.this.getKakaoAccessToken(this);
                    }
                };
            }
            else {
                daumLoginSdk$getKakaoAccessToken$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginSdk$getKakaoAccessToken$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    DaumLoginSdk.this = daumLoginSdk0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginSdk.this.getKakaoAccessToken(this);
                }
            };
        }
        Object object0 = daumLoginSdk$getKakaoAccessToken$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(daumLoginSdk$getKakaoAccessToken$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(DaumLoginStateKt.isLogout(((DaumLoginState)a.INSTANCE.getLoginStateFlow().getValue()))) {
                    return null;
                }
                DaumLoginKakaoApi daumLoginKakaoApi0 = DaumLoginKakaoApi.INSTANCE;
                Object object2 = DaumLoginKakaoApi.getAccessToken$default(daumLoginKakaoApi0, null, 1, null);
                if(object2 == null) {
                    object2 = "";
                }
                if(((CharSequence)object2).length() != 0) {
                    return object2;
                }
                daumLoginSdk$getKakaoAccessToken$10.label = 1;
                object3 = daumLoginKakaoApi0.refreshToken-IoAF18A(daumLoginSdk$getKakaoAccessToken$10);
                if(object3 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                object3 = ((kotlin.Result)object0).unbox-impl();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(kotlin.Result.isFailure-impl(object3)) {
            object3 = null;
        }
        return ((OAuthToken)object3) == null ? null : ((OAuthToken)object3).getAccessToken();
    }

    public final Object getLastLoginAccount(d d0) {
        return DaumLoginAccountRepository.INSTANCE.getLastLoginAccount(d0);
    }

    public final e0 getLoginStateFlow() {
        return a.INSTANCE.getLoginStateFlow();
    }

    public final String getMyInfoUrl() {
        DaumLoginPhase daumLoginPhase0 = net.daum.mf.login.c.getDaumLoginSdkConfig().getPhase();
        return u.Companion.getMyInfoUrl(daumLoginPhase0);
    }

    public final boolean hasDaumLoginCookie() {
        return c.INSTANCE.hasDaumLoginCookie();
    }

    public final void init(Application application0, DaumLoginPhase daumLoginPhase0, String s, String s1, String s2, boolean z, boolean z1) {
        A.checkNotNullParameter(application0, "application");
        A.checkNotNullParameter(daumLoginPhase0, "phase");
        A.checkNotNullParameter(s, "kakaoAppKey");
        if(DaumLoginSdk.a) {
            return;
        }
        DaumLoginSdk.a = true;
        net.daum.mf.login.c.access$setDaumLoginSdkConfig$p(new b(application0, daumLoginPhase0, z1));
        net.daum.mf.login.c.access$setDaumLoginWebApi$p(new DaumLoginWebApi(application0, daumLoginPhase0));
        Boolean boolean0 = Boolean.valueOf(z);
        KakaoPhase kakaoPhase0 = DaumLoginPhaseExtKt.toKakapPhase(daumLoginPhase0);
        ServerHosts serverHosts0 = ServerHostsKt.withPhase(ServerHosts.Companion, kakaoPhase0);
        Companion sdkIdentifier$Companion0 = SdkIdentifier.Companion;
        Map map0 = G0.mutableMapOf(new Pair[]{t.to("daum_sdk", "5.0.2")});
        if(s2 != null && !T.isBlank(s2)) {
            map0.put("extra_app_key", s2);
        }
        KakaoSdk.init$default(application0, s, s1, boolean0, serverHosts0, null, SdkIdentifierKt.create(sdkIdentifier$Companion0, map0), 0x20, null);
        CookieManager.getInstance().removeSessionCookies(null);
    }

    public static void init$default(DaumLoginSdk daumLoginSdk0, Application application0, DaumLoginPhase daumLoginPhase0, String s, String s1, String s2, boolean z, boolean z1, int v, Object object0) {
        daumLoginSdk0.init(application0, ((v & 2) == 0 ? daumLoginPhase0 : DaumLoginPhase.PRODUCTION), s, ((v & 8) == 0 ? s1 : null), ((v & 16) == 0 ? s2 : null), ((v & 0x20) == 0 ? z : false), ((v & 0x40) == 0 ? z1 : false));
    }

    public final boolean isLoginUrl(String s) {
        if(s != null && !T.isBlank(s)) {
            Uri uri0 = Uri.parse(s);
            A.checkNotNull(uri0);
            return net.daum.mf.login.util.p.Companion.parse(uri0) != null || q.Companion.parse(uri0) != null;
        }
        return false;
    }

    public final boolean reloadWeb(WebView webView0) {
        return f.INSTANCE.reloadWeb(webView0);
    }

    public final boolean shouldOverrideUrlLoading(WebView webView0, String s, DaumLoginWebCallback daumLoginWebCallback0) {
        A.checkNotNullParameter(daumLoginWebCallback0, "callback");
        return f.INSTANCE.shouldOverrideUrlLoading(webView0, s, daumLoginWebCallback0);
    }

    public static boolean shouldOverrideUrlLoading$default(DaumLoginSdk daumLoginSdk0, WebView webView0, String s, DaumLoginWebCallback daumLoginWebCallback0, int v, Object object0) {
        if((v & 4) != 0) {
            daumLoginWebCallback0 = new DefaultDaumLoginWebCallback(webView0);
        }
        return daumLoginSdk0.shouldOverrideUrlLoading(webView0, s, daumLoginWebCallback0);
    }

    public final void startAccountIntegration(Activity activity0, U7.a a0, U7.a a1) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(a0, "success");
        A.checkNotNullParameter(a1, "cancel");
        DaumLoginBridgeActivity.Companion.integrateAccount(activity0, a0, a1);
    }

    public final void startAccountIntegration(androidx.activity.result.f f0) {
        A.checkNotNullParameter(f0, "activityResultLauncher");
        Application application0 = net.daum.mf.login.c.getDaumLoginSdkConfig().getApplication();
        DaumLoginBridgeActivity.Companion.integrateAccount(application0, f0);
    }

    public static void startAccountIntegration$default(DaumLoginSdk daumLoginSdk0, Activity activity0, U7.a a0, U7.a a1, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = net.daum.mf.login.DaumLoginSdk.startAccountIntegration.1.INSTANCE;
        }
        if((v & 4) != 0) {
            a1 = net.daum.mf.login.DaumLoginSdk.startAccountIntegration.2.INSTANCE;
        }
        daumLoginSdk0.startAccountIntegration(activity0, a0, a1);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class net.daum.mf.login.DaumLoginSdk.startAccountIntegration.1 extends Lambda implements U7.a {
            public static final net.daum.mf.login.DaumLoginSdk.startAccountIntegration.1 INSTANCE;

            static {
                net.daum.mf.login.DaumLoginSdk.startAccountIntegration.1.INSTANCE = new net.daum.mf.login.DaumLoginSdk.startAccountIntegration.1();
            }

            public net.daum.mf.login.DaumLoginSdk.startAccountIntegration.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }


        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class net.daum.mf.login.DaumLoginSdk.startAccountIntegration.2 extends Lambda implements U7.a {
            public static final net.daum.mf.login.DaumLoginSdk.startAccountIntegration.2 INSTANCE;

            static {
                net.daum.mf.login.DaumLoginSdk.startAccountIntegration.2.INSTANCE = new net.daum.mf.login.DaumLoginSdk.startAccountIntegration.2();
            }

            public net.daum.mf.login.DaumLoginSdk.startAccountIntegration.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final Object startBackgroundLogin(d d0) {
        return kotlinx.coroutines.j.withContext(j0.getMain(), new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.DaumLoginSdk.startBackgroundLogin.2(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.DaumLoginSdk.startBackgroundLogin.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        Object object2 = DaumLoginRepository.INSTANCE.backgroundLogin-IoAF18A(this);
                        return object2 == object1 ? object1 : O7.a.boxBoolean(kotlin.Result.isSuccess-impl(object2));
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return O7.a.boxBoolean(kotlin.Result.isSuccess-impl(((kotlin.Result)object0).unbox-impl()));
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
    }

    public final void startLoginActivity(Activity activity0, U7.a a0, U7.a a1) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(a0, "success");
        A.checkNotNullParameter(a1, "cancel");
        DaumLoginBridgeActivity.Companion.login(activity0, a0, a1);
    }

    public final void startLoginActivity(androidx.activity.result.f f0) {
        A.checkNotNullParameter(f0, "activityResultLauncher");
        Application application0 = net.daum.mf.login.c.getDaumLoginSdkConfig().getApplication();
        DaumLoginBridgeActivity.Companion.login(application0, f0);
    }

    public static void startLoginActivity$default(DaumLoginSdk daumLoginSdk0, Activity activity0, U7.a a0, U7.a a1, int v, Object object0) {
        if((v & 4) != 0) {
            a1 = net.daum.mf.login.DaumLoginSdk.startLoginActivity.1.INSTANCE;
        }
        daumLoginSdk0.startLoginActivity(activity0, a0, a1);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class net.daum.mf.login.DaumLoginSdk.startLoginActivity.1 extends Lambda implements U7.a {
            public static final net.daum.mf.login.DaumLoginSdk.startLoginActivity.1 INSTANCE;

            static {
                net.daum.mf.login.DaumLoginSdk.startLoginActivity.1.INSTANCE = new net.daum.mf.login.DaumLoginSdk.startLoginActivity.1();
            }

            public net.daum.mf.login.DaumLoginSdk.startLoginActivity.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final Object startLogout(d d0) {
        if(!(this.getLoginStateFlow().getValue() instanceof Login)) {
            return L.INSTANCE;
        }
        Object object0 = kotlinx.coroutines.j.withContext(j0.getMain(), new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.DaumLoginSdk.startLogout.2(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.DaumLoginSdk.startLogout.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        Object object2 = DaumLoginRepository.INSTANCE.logout-IoAF18A(this);
                        return object2 == object1 ? object1 : kotlin.Result.box-impl(object2);
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return kotlin.Result.box-impl(((kotlin.Result)object0).unbox-impl());
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final void startLogoutWithAlert(Activity activity0, U7.a a0, U7.a a1) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(a0, "success");
        A.checkNotNullParameter(a1, "cancel");
        if(!activity0.isFinishing() && !activity0.isDestroyed()) {
            Yd.c.showAlert(activity0, new Yd.a(null, new Yd.d(net.daum.mf.login.f.daum_login_sdk_logout_message, null, 2, null), null, new U7.a(a0) {
                final Activity $activity;
                final U7.a $success;

                {
                    this.$activity = activity0;
                    this.$success = a0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    if(!this.$activity.isFinishing() && !this.$activity.isDestroyed()) {
                        l.launch$default(net.daum.mf.login.a.INSTANCE.getMain(), null, null, new p(null) {
                            final U7.a $success;
                            int label;

                            {
                                this.$success = a0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.3.2(this.$success, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.3.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        if(DaumLoginRepository.INSTANCE.logout-IoAF18A(this) == object1) {
                                            return object1;
                                        }
                                        break;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        ((kotlin.Result)object0).unbox-impl();
                                        break;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                this.$success.invoke();
                                return L.INSTANCE;
                            }
                        }, 3, null);
                    }
                }
            }, new Yd.d(0x1040000, null, 2, null), a1, null, null, null, 453, null));
        }
    }

    public static void startLogoutWithAlert$default(DaumLoginSdk daumLoginSdk0, Activity activity0, U7.a a0, U7.a a1, int v, Object object0) {
        if((v & 4) != 0) {
            a1 = net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.1.INSTANCE;
        }
        daumLoginSdk0.startLogoutWithAlert(activity0, a0, a1);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.1 extends Lambda implements U7.a {
            public static final net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.1 INSTANCE;

            static {
                net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.1.INSTANCE = new net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.1();
            }

            public net.daum.mf.login.DaumLoginSdk.startLogoutWithAlert.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final void startMailCreation(Activity activity0, U7.l l0, U7.a a0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(l0, "success");
        A.checkNotNullParameter(a0, "cancel");
        DaumLoginBridgeActivity.Companion.createMail(activity0, l0, a0);
    }

    public final void startMailCreation(androidx.activity.result.f f0) {
        A.checkNotNullParameter(f0, "activityResultLauncher");
        Application application0 = net.daum.mf.login.c.getDaumLoginSdkConfig().getApplication();
        DaumLoginBridgeActivity.Companion.createMail(application0, f0);
    }

    public static void startMailCreation$default(DaumLoginSdk daumLoginSdk0, Activity activity0, U7.l l0, U7.a a0, int v, Object object0) {
        if((v & 4) != 0) {
            a0 = net.daum.mf.login.DaumLoginSdk.startMailCreation.1.INSTANCE;
        }
        daumLoginSdk0.startMailCreation(activity0, l0, a0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class net.daum.mf.login.DaumLoginSdk.startMailCreation.1 extends Lambda implements U7.a {
            public static final net.daum.mf.login.DaumLoginSdk.startMailCreation.1 INSTANCE;

            static {
                net.daum.mf.login.DaumLoginSdk.startMailCreation.1.INSTANCE = new net.daum.mf.login.DaumLoginSdk.startMailCreation.1();
            }

            public net.daum.mf.login.DaumLoginSdk.startMailCreation.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return L.INSTANCE;
            }

            public final void invoke() {
            }
        }

    }

    public final boolean startRefreshLogin() {
        return DaumLoginRepository.INSTANCE.refreshLogin();
    }

    public final void syncLoginStateWithCookie() {
        l.launch$default(net.daum.mf.login.a.INSTANCE.getMain(), null, null, new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.DaumLoginSdk.syncLoginStateWithCookie.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.DaumLoginSdk.syncLoginStateWithCookie.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                DaumLoginRepository.INSTANCE.syncWithCookie();
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

