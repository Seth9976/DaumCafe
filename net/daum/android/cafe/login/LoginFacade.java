package net.daum.android.cafe.login;

import U7.l;
import U7.p;
import Yb.f;
import Yb.g;
import android.content.Context;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.G;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.WithLifecycleStateKt;
import androidx.lifecycle.y;
import androidx.room.P;
import i7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.F;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl;
import net.daum.android.cafe.q0;

public final class LoginFacade {
    public static final int $stable;
    public static final LoginFacade INSTANCE;
    public static final m a;

    static {
        LoginFacade.INSTANCE = new LoginFacade();  // 初始化器: Ljava/lang/Object;-><init>()V
        LoginFacade.a = j0.getMain().getImmediate().plus(o1.SupervisorJob$default(null, 1, null));
        LoginFacade.$stable = 8;
    }

    public static final f access$getLoginState(LoginFacade loginFacade0) {
        loginFacade0.getClass();
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        return (f)((DaumLoginRepositoryImpl)((F)(((d)object0))).getLoginRepository()).getLoginStateFlow().getValue();
    }

    public static final net.daum.android.cafe.feature.login.domain.repository.a access$getRepository(LoginFacade loginFacade0) {
        loginFacade0.getClass();
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        return ((F)(((d)object0))).getLoginRepository();
    }

    public final Object awaitLoginResult(kotlin.coroutines.d d0) {
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        return ((DaumLoginRepositoryImpl)((F)(((d)object0))).getLoginRepository()).awaitLoginState(d0);
    }

    public final String getDaumId() {
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        g g0 = ((f)((DaumLoginRepositoryImpl)((F)(((d)object0))).getLoginRepository()).getLoginStateFlow().getValue()).getData();
        if(g0 != null) {
            String s = g0.getDaumId();
            return s == null ? "" : s;
        }
        return "";
    }

    @kotlin.f
    public static void getDaumId$annotations() {
    }

    public final String getDaumLoginCookieString() {
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        return ((Wb.a)((F)(((d)object0))).getLoginFeature()).getLoginCookieString();
    }

    public final String getSimpleAccountInfo() {
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        g g0 = ((f)((DaumLoginRepositoryImpl)((F)(((d)object0))).getLoginRepository()).getLoginStateFlow().getValue()).getData();
        if(g0 != null) {
            String s = g0.toString();
            return s == null ? "" : s;
        }
        return "";
    }

    public final String getUserId() {
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        g g0 = ((f)((DaumLoginRepositoryImpl)((F)(((d)object0))).getLoginRepository()).getLoginStateFlow().getValue()).getData();
        if(g0 != null) {
            String s = g0.getUserId();
            return s == null ? "" : s;
        }
        return "";
    }

    public final boolean isLoggedIn() {
        q0 q00 = MainApplication.Companion;
        Context context0 = q00.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Class class0 = d.class;
        Object object0 = a.get(context0, class0);
        A.checkNotNullExpressionValue(object0, "get(...)");
        if(((f)((DaumLoginRepositoryImpl)((F)(((d)object0))).getLoginRepository()).getLoginStateFlow().getValue()).isLogin()) {
            Context context1 = q00.getInstance().getApplicationContext();
            A.checkNotNullExpressionValue(context1, "getApplicationContext(...)");
            Object object1 = a.get(context1, class0);
            A.checkNotNullExpressionValue(object1, "get(...)");
            g g0 = ((f)((DaumLoginRepositoryImpl)((F)(((d)object1))).getLoginRepository()).getLoginStateFlow().getValue()).getData();
            return (g0 == null ? null : g0.getUserId()) != null;
        }
        return false;
    }

    public final boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        A.checkNotNullParameter(webView0, "view");
        A.checkNotNullParameter(s, "url");
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        return ((Wb.a)((F)(((d)object0))).getLoginFeature()).shouldOverrideUrlLoading(webView0, s);
    }

    public final void startAccountIntegration(ComponentActivity componentActivity0) {
        A.checkNotNullParameter(componentActivity0, "activity");
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        ((Wb.a)((F)(((d)object0))).getLoginFeature()).startAccountIntegration(componentActivity0);
    }

    public final void startLogin(ComponentActivity componentActivity0, l l0, U7.a a0) {
        b b0 = new b(componentActivity0, l0, a0, 1);
        V v0 = componentActivity0 == null ? W.CoroutineScope(LoginFacade.a) : G.getLifecycleScope(componentActivity0);
        kotlinx.coroutines.l.launch$default(v0, null, null, new LoginFacade.startRefreshLogin.1(l0, b0, null), 3, null);
    }

    @kotlin.f
    public final void startLogin(ComponentActivity componentActivity0, Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "onLoginSuccess");
        LoginFacade.startLogin$default(this, componentActivity0, runnable0, null, 4, null);
    }

    @kotlin.f
    public final void startLogin(ComponentActivity componentActivity0, Runnable runnable0, Runnable runnable1) {
        A.checkNotNullParameter(runnable0, "onLoginSuccess");
        this.startLogin(componentActivity0, new net.daum.android.cafe.login.a(runnable0, 0), new P(runnable1, 2));
    }

    public static void startLogin$default(LoginFacade loginFacade0, ComponentActivity componentActivity0, l l0, U7.a a0, int v, Object object0) {
        if((v & 1) != 0) {
            componentActivity0 = null;
        }
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            a0 = null;
        }
        loginFacade0.startLogin(componentActivity0, l0, a0);
    }

    public static void startLogin$default(LoginFacade loginFacade0, ComponentActivity componentActivity0, Runnable runnable0, Runnable runnable1, int v, Object object0) {
        if((v & 4) != 0) {
            runnable1 = null;
        }
        loginFacade0.startLogin(componentActivity0, runnable0, runnable1);
    }

    public final void startLoginActivity(ComponentActivity componentActivity0, l l0, U7.a a0) {
        A.checkNotNullParameter(componentActivity0, "activity");
        Context context0 = MainApplication.Companion.getInstance().getApplicationContext();
        A.checkNotNullExpressionValue(context0, "getApplicationContext(...)");
        Object object0 = a.get(context0, d.class);
        A.checkNotNullExpressionValue(object0, "get(...)");
        Xb.a.startLoginActivity$default(((F)(((d)object0))).getLoginFeature(), componentActivity0, new b(componentActivity0, l0, a0, 0), null, 4, null);

        @O7.d(c = "net.daum.android.cafe.login.LoginFacade$startLoginActivity$2$1", f = "LoginFacade.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {0xC4}, m = "invokeSuspend", n = {"$this$withStarted$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withStarted", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"})
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.login.LoginFacade.startLoginActivity.2.1 extends SuspendLambda implements p {
            final ComponentActivity $activity;
            final U7.a $onLoginErrorOrLogout;
            final l $onLoginSuccess;
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            boolean Z$0;
            int label;

            public net.daum.android.cafe.login.LoginFacade.startLoginActivity.2.1(ComponentActivity componentActivity0, l l0, U7.a a0, kotlin.coroutines.d d0) {
                this.$activity = componentActivity0;
                this.$onLoginSuccess = l0;
                this.$onLoginErrorOrLogout = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.login.LoginFacade.startLoginActivity.2.1(this.$activity, this.$onLoginSuccess, this.$onLoginErrorOrLogout, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.login.LoginFacade.startLoginActivity.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        l l0 = this.$onLoginSuccess;
                        U7.a a0 = this.$onLoginErrorOrLogout;
                        y y0 = this.$activity.getLifecycle();
                        Lifecycle.State lifecycle$State0 = Lifecycle.State.STARTED;
                        c1 c10 = j0.getMain().getImmediate();
                        boolean z = c10.isDispatchNeeded(this.getContext());
                        if(z) {
                        label_22:
                            net.daum.android.cafe.login.LoginFacade.startLoginActivity.2.1.invokeSuspend..inlined.withStarted.1 loginFacade$startLoginActivity$2$1$invokeSuspend$$inlined$withStarted$10 = new U7.a(a0) {
                                final U7.a $onLoginErrorOrLogout$inlined;
                                final l $onLoginSuccess$inlined;

                                {
                                    this.$onLoginSuccess$inlined = l0;
                                    this.$onLoginErrorOrLogout$inlined = a0;
                                    super(0);
                                }

                                @Override  // U7.a
                                public final Object invoke() {
                                    f f0 = LoginFacade.access$getLoginState(LoginFacade.INSTANCE);
                                    if(f0 instanceof Yb.a) {
                                        g g0 = ((Yb.a)f0).getData();
                                        l l0 = this.$onLoginSuccess$inlined;
                                        if(l0 != null) {
                                            l0.invoke(g0);
                                        }
                                    }
                                    if(f0 instanceof Yb.b) {
                                        U7.a a0 = this.$onLoginErrorOrLogout$inlined;
                                        if(a0 != null) {
                                            a0.invoke();
                                        }
                                    }
                                    return L.INSTANCE;
                                }
                            };
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.Z$0 = z;
                            this.label = 1;
                            if(WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, z, c10, loginFacade$startLoginActivity$2$1$invokeSuspend$$inlined$withStarted$10, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                                throw new LifecycleDestroyedException();
                            }
                            if(y0.getCurrentState().compareTo(lifecycle$State0) >= 0) {
                                f f0 = LoginFacade.access$getLoginState(LoginFacade.INSTANCE);
                                if(f0 instanceof Yb.a) {
                                    g g0 = ((Yb.a)f0).getData();
                                    if(l0 != null) {
                                        l0.invoke(g0);
                                    }
                                }
                                if(f0 instanceof Yb.b && a0 != null) {
                                    a0.invoke();
                                    return L.INSTANCE;
                                }
                            }
                            else {
                                goto label_22;
                            }
                        }
                        return L.INSTANCE;
                    }
                    case 1: {
                        c1 c11 = (c1)this.L$3;
                        Lifecycle.State lifecycle$State1 = (Lifecycle.State)this.L$2;
                        y y1 = (y)this.L$1;
                        androidx.lifecycle.F f1 = (androidx.lifecycle.F)this.L$0;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }

    }

    @kotlin.f
    public final void startLoginActivity(ComponentActivity componentActivity0, Runnable runnable0) {
        A.checkNotNullParameter(componentActivity0, "activity");
        A.checkNotNullParameter(runnable0, "onLoginSuccess");
        LoginFacade.startLoginActivity$default(this, componentActivity0, new net.daum.android.cafe.login.a(runnable0, 1), null, 4, null);
    }

    public static void startLoginActivity$default(LoginFacade loginFacade0, ComponentActivity componentActivity0, l l0, U7.a a0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            a0 = null;
        }
        loginFacade0.startLoginActivity(componentActivity0, l0, a0);
    }

    public final void startLoginWithShowDialogWhenError(ComponentActivity componentActivity0, l l0, U7.a a0) {
        A.checkNotNullParameter(componentActivity0, "activity");
        b b0 = new b(componentActivity0, l0, a0, 2);
        V v0 = componentActivity0 == null ? W.CoroutineScope(LoginFacade.a) : G.getLifecycleScope(componentActivity0);
        kotlinx.coroutines.l.launch$default(v0, null, null, new LoginFacade.startRefreshLogin.1(l0, b0, null), 3, null);
    }

    public static void startLoginWithShowDialogWhenError$default(LoginFacade loginFacade0, ComponentActivity componentActivity0, l l0, U7.a a0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            a0 = null;
        }
        loginFacade0.startLoginWithShowDialogWhenError(componentActivity0, l0, a0);
    }
}

