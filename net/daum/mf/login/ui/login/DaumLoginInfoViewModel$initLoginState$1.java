package net.daum.mf.login.ui.login;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.flow.StateFlowImpl;
import net.daum.mf.login.model.DaumLoginAccount;
import net.daum.mf.login.model.DaumLoginState.InProgress;
import net.daum.mf.login.model.DaumLoginState.Result.Login;
import net.daum.mf.login.model.DaumLoginState.Result.Logout;
import net.daum.mf.login.model.DaumLoginState;
import net.daum.mf.login.model.DaumLoginStateKt;

@d(c = "net.daum.mf.login.ui.login.DaumLoginInfoViewModel$initLoginState$1", f = "DaumLoginInfoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginState;", "state", "Lkotlin/L;", "<anonymous>", "(Lnet/daum/mf/login/model/DaumLoginState;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInfoViewModel.initLoginState.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public DaumLoginInfoViewModel.initLoginState.1(DaumLoginInfoViewModel daumLoginInfoViewModel0, kotlin.coroutines.d d0) {
        DaumLoginInfoViewModel.this = daumLoginInfoViewModel0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DaumLoginInfoViewModel.initLoginState.1(DaumLoginInfoViewModel.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((DaumLoginState)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(DaumLoginState daumLoginState0, kotlin.coroutines.d d0) {
        return ((DaumLoginInfoViewModel.initLoginState.1)this.create(daumLoginState0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        DaumLoginState daumLoginState0 = (DaumLoginState)this.L$0;
        DaumLoginInfoViewModel daumLoginInfoViewModel0 = DaumLoginInfoViewModel.this;
        if(daumLoginState0 instanceof InProgress) {
            ((StateFlowImpl)DaumLoginInfoViewModel.access$get_uiState$p(daumLoginInfoViewModel0)).setValue(e.INSTANCE);
        }
        DaumLoginInfoViewModel daumLoginInfoViewModel1 = DaumLoginInfoViewModel.this;
        if(daumLoginState0 instanceof Login) {
            DaumLoginAccount daumLoginAccount0 = DaumLoginStateKt.getLoginAccountOrNull(daumLoginState0);
            if(daumLoginAccount0 != null) {
                ((StateFlowImpl)DaumLoginInfoViewModel.access$get_uiState$p(daumLoginInfoViewModel1)).setValue(new f(daumLoginAccount0.getLoginId()));
            }
        }
        DaumLoginInfoViewModel daumLoginInfoViewModel2 = DaumLoginInfoViewModel.this;
        if(daumLoginState0 instanceof Logout) {
            ((StateFlowImpl)DaumLoginInfoViewModel.access$get_uiState$p(daumLoginInfoViewModel2)).setValue(g.INSTANCE);
        }
        return L.INSTANCE;
    }
}

