package net.daum.android.cafe.v5.presentation.base;

import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.O;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.i;

public class h implements U, r {
    public static final int $stable = 8;
    public final O b;
    public Object c;

    public h(O o0) {
        A.checkNotNullParameter(o0, "mutableSharedFlow");
        super();
        this.b = o0;
    }

    public static Object a(h h0, Object object0, d d0) {
        CafeFlow.CafeSharedFlowImpl.emit.1 cafeFlow$CafeSharedFlowImpl$emit$10;
        if(d0 instanceof CafeFlow.CafeSharedFlowImpl.emit.1) {
            cafeFlow$CafeSharedFlowImpl$emit$10 = (CafeFlow.CafeSharedFlowImpl.emit.1)d0;
            int v = cafeFlow$CafeSharedFlowImpl$emit$10.label;
            if((v & 0x80000000) == 0) {
                cafeFlow$CafeSharedFlowImpl$emit$10 = new CafeFlow.CafeSharedFlowImpl.emit.1(h0, d0);
            }
            else {
                cafeFlow$CafeSharedFlowImpl$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeFlow$CafeSharedFlowImpl$emit$10 = new CafeFlow.CafeSharedFlowImpl.emit.1(h0, d0);
        }
        Object object1 = cafeFlow$CafeSharedFlowImpl$emit$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(cafeFlow$CafeSharedFlowImpl$emit$10.label) {
            case 0: {
                kotlin.r.throwOnFailure(object1);
                cafeFlow$CafeSharedFlowImpl$emit$10.L$0 = h0;
                cafeFlow$CafeSharedFlowImpl$emit$10.L$1 = object0;
                cafeFlow$CafeSharedFlowImpl$emit$10.label = 1;
                if(h0.b.emit(object0, cafeFlow$CafeSharedFlowImpl$emit$10) == object2) {
                    return object2;
                }
                break;
            }
            case 1: {
                object0 = cafeFlow$CafeSharedFlowImpl$emit$10.L$1;
                h0 = (h)cafeFlow$CafeSharedFlowImpl$emit$10.L$0;
                kotlin.r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        h0.c = object0;
        return L.INSTANCE;
    }

    public final O asMutableSharedFlow() {
        return this.b;
    }

    @Override  // kotlinx.coroutines.flow.U, net.daum.android.cafe.v5.presentation.base.r
    public Object collect(i i0, d d0) {
        return this.b.collect(i0, d0);
    }

    public Object emit(Object object0, d d0) {
        return h.a(this, object0, d0);
    }

    @Override  // kotlinx.coroutines.flow.U, net.daum.android.cafe.v5.presentation.base.r
    public List getReplayCache() {
        return this.b.getReplayCache();
    }

    public final Object lastValue() {
        return this.c;
    }

    public boolean tryEmit(Object object0) {
        boolean z = this.b.tryEmit(object0);
        if(z) {
            this.c = object0;
        }
        return z;
    }
}

