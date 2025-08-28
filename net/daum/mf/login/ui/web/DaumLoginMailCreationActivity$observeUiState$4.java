package net.daum.mf.login.ui.web;

import O7.d;
import U7.p;
import Wd.c;
import android.widget.FrameLayout;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.mf.login.ui.web.DaumLoginMailCreationActivity$observeUiState$4", f = "DaumLoginMailCreationActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "<anonymous>", "(Z)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginMailCreationActivity.observeUiState.4 extends SuspendLambda implements p {
    boolean Z$0;
    int label;

    public DaumLoginMailCreationActivity.observeUiState.4(DaumLoginMailCreationActivity daumLoginMailCreationActivity0, kotlin.coroutines.d d0) {
        DaumLoginMailCreationActivity.this = daumLoginMailCreationActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DaumLoginMailCreationActivity.observeUiState.4(DaumLoginMailCreationActivity.this, d0);
        d1.Z$0 = ((Boolean)object0).booleanValue();
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(boolean z, kotlin.coroutines.d d0) {
        return ((DaumLoginMailCreationActivity.observeUiState.4)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        boolean z = this.Z$0;
        c c0 = DaumLoginMailCreationActivity.access$getBinding$p(DaumLoginMailCreationActivity.this);
        c c1 = null;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            c0 = null;
        }
        A.checkNotNullExpressionValue(c0.loading, "loading");
        int v = 8;
        c0.loading.setVisibility((z ? 0 : 8));
        c c2 = DaumLoginMailCreationActivity.access$getBinding$p(DaumLoginMailCreationActivity.this);
        if(c2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            c1 = c2;
        }
        FrameLayout frameLayout0 = c1.webViewContainer;
        A.checkNotNullExpressionValue(frameLayout0, "webViewContainer");
        if(!z) {
            v = 0;
        }
        frameLayout0.setVisibility(v);
        return L.INSTANCE;
    }
}

