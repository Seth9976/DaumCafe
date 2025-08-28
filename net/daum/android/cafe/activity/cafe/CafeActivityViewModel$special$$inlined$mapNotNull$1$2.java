package net.daum.android.cafe.activity.cafe;

import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class CafeActivityViewModel.special..inlined.mapNotNull.1.2 implements i {
    public final i b;
    public final O c;

    public CafeActivityViewModel.special..inlined.mapNotNull.1.2(i i0, O o0) {
        this.b = i0;
        this.c = o0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.activity.cafe.CafeActivityViewModel.special..inlined.mapNotNull.1.2.1 cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10;
        if(d0 instanceof net.daum.android.cafe.activity.cafe.CafeActivityViewModel.special..inlined.mapNotNull.1.2.1) {
            cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10 = (net.daum.android.cafe.activity.cafe.CafeActivityViewModel.special..inlined.mapNotNull.1.2.1)d0;
            int v = cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.label;
            if((v & 0x80000000) == 0) {
                cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        CafeActivityViewModel.special..inlined.mapNotNull.1.2.this = cafeActivityViewModel$special$$inlined$mapNotNull$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeActivityViewModel.special..inlined.mapNotNull.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    CafeActivityViewModel.special..inlined.mapNotNull.1.2.this = cafeActivityViewModel$special$$inlined$mapNotNull$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeActivityViewModel.special..inlined.mapNotNull.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Pair pair0 = O.access$withCafeInfo(this.c, ((A0)object0));
                if(pair0 != null) {
                    cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$0 = null;
                    cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$1 = null;
                    cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$2 = null;
                    cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$3 = null;
                    cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$4 = null;
                    cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.I$0 = 0;
                    cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.label = 1;
                    if(this.b.emit(pair0, cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                Pair pair1 = (Pair)cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$4;
                i i0 = (i)cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$3;
                net.daum.android.cafe.activity.cafe.CafeActivityViewModel.special..inlined.mapNotNull.1.2.1 cafeActivityViewModel$special$$inlined$mapNotNull$1$2$11 = (net.daum.android.cafe.activity.cafe.CafeActivityViewModel.special..inlined.mapNotNull.1.2.1)cafeActivityViewModel$special$$inlined$mapNotNull$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

