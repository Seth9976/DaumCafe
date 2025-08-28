package net.daum.android.cafe.activity;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2 implements i {
    public final i b;

    public CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.1 cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10;
        if(d0 instanceof net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.1) {
            cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10 = (net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.1)d0;
            int v = cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.label;
            if((v & 0x80000000) == 0) {
                cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.this = cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.this = cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                A.reifiedOperationMarker(3, "E");
                if(object0 != null) {
                    cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.L$0 = null;
                    cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.L$1 = null;
                    cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.L$2 = null;
                    cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.L$3 = null;
                    cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.I$0 = 0;
                    cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.label = 1;
                    if(this.b.emit(object0, cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                i i0 = (i)cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.L$3;
                net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.1 cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$11 = (net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.1)cafeEventFeature$observeEvents$$inlined$filterIsInstance$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object emit$$forInline(Object object0, d d0) {
        new net.daum.android.cafe.activity.CafeEventFeature.observeEvents..inlined.filterIsInstance.1.2.1(this, d0);
        A.reifiedOperationMarker(3, "E");
        if(object0 != null) {
            this.b.emit(object0, d0);
        }
        return L.INSTANCE;
    }
}

