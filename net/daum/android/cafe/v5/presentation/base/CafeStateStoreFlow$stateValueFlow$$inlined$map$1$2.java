package net.daum.android.cafe.v5.presentation.base;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;

public final class CafeStateStoreFlow.stateValueFlow..inlined.map.1.2 implements i {
    public final i b;
    public final s c;
    public final CafeStateStoreFlow d;

    public CafeStateStoreFlow.stateValueFlow..inlined.map.1.2(i i0, s s0, CafeStateStoreFlow cafeStateStoreFlow0) {
        this.b = i0;
        this.c = s0;
        this.d = cafeStateStoreFlow0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        s s1;
        i i1;
        int v1;
        CafeAsyncState cafeAsyncState0;
        net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.1 cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.1) {
            cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.1)d0;
            int v = cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    int label;
                    Object result;

                    {
                        CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.this = cafeStateStoreFlow$stateValueFlow$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int label;
                Object result;

                {
                    CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.this = cafeStateStoreFlow$stateValueFlow$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                cafeAsyncState0 = (CafeAsyncState)object0;
                v1 = 0;
                i1 = this.b;
                s s0 = this.c;
                if(s0 == null) {
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$0 = null;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$1 = null;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$2 = null;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$3 = null;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$4 = i1;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$5 = null;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$6 = cafeAsyncState0;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.I$0 = 0;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.I$1 = 0;
                    cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.label = 1;
                    Object object3 = CafeStateStoreFlow.access$awaitState(this.d, cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10);
                    if(object3 == object2) {
                        return object2;
                    }
                    s1 = (s)object3;
                }
                else {
                    s1 = s0;
                }
                break;
            }
            case 1: {
                int v2 = cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.I$0;
                cafeAsyncState0 = (CafeAsyncState)cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$6;
                d d1 = (d)cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$5;
                i i2 = (i)cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$4;
                i i3 = (i)cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.1 cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$12 = (net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.1)cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                v1 = v2;
                i1 = i2;
                s1 = (s)object1;
                break;
            }
            case 2: {
                i i0 = (i)cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.1 cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow.stateValueFlow..inlined.map.1.2.1)cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        W w0 = new W(s1, cafeAsyncState0);
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$0 = null;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$1 = null;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$2 = null;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$3 = null;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$4 = null;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$5 = null;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.L$6 = null;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.I$0 = v1;
        cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10.label = 2;
        return i1.emit(w0, cafeStateStoreFlow$stateValueFlow$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
    }
}

