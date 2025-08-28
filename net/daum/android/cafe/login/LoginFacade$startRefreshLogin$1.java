package net.daum.android.cafe.login;

import O7.d;
import O7.i;
import U7.a;
import U7.l;
import U7.p;
import Yb.b;
import Yb.f;
import Yb.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl;
import net.daum.android.cafe.util.AppStateSender;

@d(c = "net.daum.android.cafe.login.LoginFacade$startRefreshLogin$1", f = "LoginFacade.kt", i = {1, 1, 1, 1, 1}, l = {0x9A, 0xA1}, m = "invokeSuspend", n = {"loginState", "this_$iv", "it", "$i$f$onLogout", "$i$a$-onLogout-LoginFacade$startRefreshLogin$1$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1"})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class LoginFacade.startRefreshLogin.1 extends SuspendLambda implements p {
    final a $onLoginErrorOrLogout;
    final l $onLoginSuccess;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    public LoginFacade.startRefreshLogin.1(l l0, a a0, kotlin.coroutines.d d0) {
        this.$onLoginSuccess = l0;
        this.$onLoginErrorOrLogout = a0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new LoginFacade.startRefreshLogin.1(this.$onLoginSuccess, this.$onLoginErrorOrLogout, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((LoginFacade.startRefreshLogin.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        b b1;
        String s;
        AppStateSender appStateSender1;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                net.daum.android.cafe.feature.login.domain.repository.a a0 = LoginFacade.access$getRepository(LoginFacade.INSTANCE);
                this.label = 1;
                object0 = ((DaumLoginRepositoryImpl)a0).refreshLoginState(this);
                if(object0 == object1) {
                    return object1;
                }
                goto label_10;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_10:
                l l0 = this.$onLoginSuccess;
                if(((f)object0) instanceof Yb.a) {
                    g g0 = ((Yb.a)(((f)object0))).getData();
                    if(l0 != null) {
                        l0.invoke(g0);
                    }
                }
                a a1 = this.$onLoginErrorOrLogout;
                if(((f)object0) instanceof b) {
                    b b0 = (b)(((f)object0));
                    a1.invoke();
                    AppStateSender appStateSender0 = AppStateSender.INSTANCE;
                    net.daum.android.cafe.feature.login.domain.repository.a a2 = LoginFacade.access$getRepository(LoginFacade.INSTANCE);
                    this.L$0 = i.nullOutSpilledVariable(((f)object0));
                    this.L$1 = (f)object0;
                    this.L$2 = b0;
                    this.L$3 = "RefreshLogin";
                    this.L$4 = appStateSender0;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.label = 2;
                    Object object2 = ((DaumLoginRepositoryImpl)a2).getLastLoginUserId(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    appStateSender1 = appStateSender0;
                    s = "RefreshLogin";
                    object0 = object2;
                    b1 = b0;
                    appStateSender1.sendFailureLog(s, "latestUserId:" + object0 + "|loginResult:" + b1);
                    return L.INSTANCE;
                }
                return L.INSTANCE;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        appStateSender1 = (AppStateSender)this.L$4;
        s = (String)this.L$3;
        b1 = (b)this.L$2;
        f f0 = (f)this.L$1;
        f f1 = (f)this.L$0;
        r.throwOnFailure(object0);
        appStateSender1.sendFailureLog(s, "latestUserId:" + object0 + "|loginResult:" + b1);
        return L.INSTANCE;
    }
}

