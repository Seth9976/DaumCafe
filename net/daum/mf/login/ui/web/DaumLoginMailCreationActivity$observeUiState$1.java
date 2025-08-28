package net.daum.mf.login.ui.web;

import O7.d;
import U7.p;
import android.content.Intent;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.mf.login.ui.web.DaumLoginMailCreationActivity$observeUiState$1", f = "DaumLoginMailCreationActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnet/daum/mf/login/ui/web/l;", "it", "Lkotlin/L;", "<anonymous>", "(Lnet/daum/mf/login/ui/web/l;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginMailCreationActivity.observeUiState.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public DaumLoginMailCreationActivity.observeUiState.1(DaumLoginMailCreationActivity daumLoginMailCreationActivity0, kotlin.coroutines.d d0) {
        DaumLoginMailCreationActivity.this = daumLoginMailCreationActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DaumLoginMailCreationActivity.observeUiState.1(DaumLoginMailCreationActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((l)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(l l0, kotlin.coroutines.d d0) {
        return ((DaumLoginMailCreationActivity.observeUiState.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Intent intent0 = ((l)this.L$0).getResult().toIntent();
        DaumLoginMailCreationActivity.this.setResult(-1, intent0);
        DaumLoginMailCreationActivity.this.finish();
        DaumLoginMailCreationActivity.access$getViewModel(DaumLoginMailCreationActivity.this).consumeSuccess();
        return L.INSTANCE;
    }
}

