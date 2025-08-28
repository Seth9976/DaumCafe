package net.daum.mf.login.ui.login;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.mf.login.ui.login.DaumLoginInfoActivity$setupLoginInfo$3", f = "DaumLoginInfoActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnet/daum/mf/login/ui/login/g;", "it", "Lkotlin/L;", "<anonymous>", "(Lnet/daum/mf/login/ui/login/g;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInfoActivity.setupLoginInfo.3 extends SuspendLambda implements p {
    int label;

    public DaumLoginInfoActivity.setupLoginInfo.3(DaumLoginInfoActivity daumLoginInfoActivity0, kotlin.coroutines.d d0) {
        DaumLoginInfoActivity.this = daumLoginInfoActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DaumLoginInfoActivity.setupLoginInfo.3(DaumLoginInfoActivity.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((g)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(g g0, kotlin.coroutines.d d0) {
        return ((DaumLoginInfoActivity.setupLoginInfo.3)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        DaumLoginInfoActivity.this.setResult(-1);
        DaumLoginInfoActivity.this.finish();
        return L.INSTANCE;
    }
}

