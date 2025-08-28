package net.daum.android.cafe.v5.presentation.base;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.v5.presentation.base.CafeFlow$CafeSharedFlowImpl", f = "CafeFlow.kt", i = {0, 0}, l = {61}, m = "emit$suspendImpl", n = {"$this", "value"}, s = {"L$0", "L$1"})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class CafeFlow.CafeSharedFlowImpl.emit.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public CafeFlow.CafeSharedFlowImpl.emit.1(h h0, kotlin.coroutines.d d0) {
        h.this = h0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return h.a(h.this, null, this);
    }
}

