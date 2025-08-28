package net.daum.mf.login.ui;

import O7.d;
import U7.p;
import android.widget.Toast;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.mf.login.f;

@d(c = "net.daum.mf.login.ui.DaumLoginBridgeActivity$setupResult$2", f = "DaumLoginBridgeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnet/daum/mf/login/ui/t;", "it", "Lkotlin/L;", "<anonymous>", "(Lnet/daum/mf/login/ui/t;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginBridgeActivity.setupResult.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public DaumLoginBridgeActivity.setupResult.2(DaumLoginBridgeActivity daumLoginBridgeActivity0, kotlin.coroutines.d d0) {
        DaumLoginBridgeActivity.this = daumLoginBridgeActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DaumLoginBridgeActivity.setupResult.2(DaumLoginBridgeActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((t)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(t t0, kotlin.coroutines.d d0) {
        return ((DaumLoginBridgeActivity.setupResult.2)this.create(t0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        t t0 = (t)this.L$0;
        if(A.areEqual(t0, s.INSTANCE)) {
            DaumLoginBridgeActivity.access$onSuccess(DaumLoginBridgeActivity.this);
        }
        else if(A.areEqual(t0, net.daum.mf.login.ui.r.INSTANCE)) {
            Toast.makeText(DaumLoginBridgeActivity.this, f.daum_login_sdk_kakao_login_faliure_message, 0).show();
            DaumLoginBridgeActivity.access$onFailure(DaumLoginBridgeActivity.this);
        }
        else if(A.areEqual(t0, q.INSTANCE)) {
            DaumLoginBridgeActivity.access$onFailure(DaumLoginBridgeActivity.this);
        }
        DaumLoginBridgeActivity.access$getViewModel(DaumLoginBridgeActivity.this).consumeResult();
        return L.INSTANCE;
    }
}

