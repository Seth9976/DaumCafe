package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import Yb.g;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.v5.data.repository.x;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeUserStatusEventCollector$connectUserStatusEvent$2", f = "OcafeUserStatusEventCollector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "param", "Lnet/daum/android/cafe/v5/data/repository/CheckProfileParam;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeUserStatusEventCollector.connectUserStatusEvent.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeUserStatusEventCollector.connectUserStatusEvent.2(y y0, kotlin.coroutines.d d0) {
        y.this = y0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeUserStatusEventCollector.connectUserStatusEvent.2(y.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((x)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(x x0, kotlin.coroutines.d d0) {
        return ((OcafeUserStatusEventCollector.connectUserStatusEvent.2)this.create(x0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        x x0 = (x)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        net.daum.android.cafe.v5.presentation.screen.ocafe.d d0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.d(3, y.this, x0);
        v v0 = new v(y.this, 0);
        LoginFacade.INSTANCE.startLogin(y.access$getActivity$p(y.this), d0, v0);
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$1(y y0, x x0, g g0) {
        y.access$getActivity$p(y0).runOnUiThread(new w(x0, 0));
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$1$lambda$0(x x0) {
        x0.getDoOnLoginCompleted().invoke();
    }

    private static final L invokeSuspend$lambda$2(y y0) {
        u u0 = y0.getListener();
        if(u0 != null) {
            u0.onLoginFailed();
        }
        return L.INSTANCE;
    }
}

