package net.daum.android.cafe.v5.presentation.base;

import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;

public final class CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2 implements i {
    public final i b;
    public final q c;

    public CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2(i i0, q q0) {
        this.b = i0;
        this.c = q0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        i i2;
        int v1;
        W w0;
        net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.1 cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.1) {
            cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.1)d0;
            int v = cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    int label;
                    Object result;

                    {
                        CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.this = cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                int label;
                Object result;

                {
                    CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.this = cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                w0 = (W)object0;
                v1 = 0;
                i i1 = this.b;
                if(w0.getAsyncState() instanceof Success) {
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$0 = null;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$1 = null;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$2 = null;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$3 = null;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$4 = i1;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$5 = null;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$6 = null;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$7 = w0;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.I$0 = 0;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.I$1 = 0;
                    cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.label = 1;
                    object1 = this.c.invoke(w0.getState(), ((Success)w0.getAsyncState()).getData(), cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10);
                    if(object1 == object2) {
                        return object2;
                    }
                    i2 = i1;
                    w0 = W.copy$default(w0, object1, null, 2, null);
                }
                else {
                    i2 = i1;
                }
                break;
            }
            case 1: {
                int v2 = cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.I$0;
                w0 = (W)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$7;
                W w1 = (W)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$6;
                d d1 = (d)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$5;
                i2 = (i)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$4;
                i i3 = (i)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.1 cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$12 = (net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.1)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                v1 = v2;
                w0 = W.copy$default(w0, object1, null, 2, null);
                break;
            }
            case 2: {
                i i0 = (i)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.1 cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.mapIfSuccess..inlined.map.1.2.1)cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$0 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$1 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$2 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$3 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$4 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$5 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$6 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.L$7 = null;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.I$0 = v1;
        cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10.label = 2;
        return i2.emit(w0, cafeStateStoreFlow$mapIfSuccess$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
    }
}

