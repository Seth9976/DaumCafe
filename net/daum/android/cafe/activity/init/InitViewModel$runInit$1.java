package net.daum.android.cafe.activity.init;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.activity.init.InitViewModel", f = "InitViewModel.kt", i = {1, 1}, l = {35, 36}, m = "runInit", n = {"$this$runInit_u24lambda_u240", "$i$a$-run-InitViewModel$runInit$2"}, s = {"L$0", "I$0"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class InitViewModel.runInit.1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    Object result;

    public InitViewModel.runInit.1(InitViewModel initViewModel0, kotlin.coroutines.d d0) {
        InitViewModel.this = initViewModel0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return InitViewModel.access$runInit(InitViewModel.this, this);
    }
}

