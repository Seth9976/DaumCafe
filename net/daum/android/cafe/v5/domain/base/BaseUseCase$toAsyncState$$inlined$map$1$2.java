package net.daum.android.cafe.v5.domain.base;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;

public final class BaseUseCase.toAsyncState..inlined.map.1.2 implements i {
    public final i b;
    public final p c;

    public BaseUseCase.toAsyncState..inlined.map.1.2(i i0, p p0) {
        this.b = i0;
        this.c = p0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        Object object3;
        int v1;
        i i1;
        net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState..inlined.map.1.2.1 baseUseCase$toAsyncState$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState..inlined.map.1.2.1) {
            baseUseCase$toAsyncState$$inlined$map$1$2$10 = (net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState..inlined.map.1.2.1)d0;
            int v = baseUseCase$toAsyncState$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                baseUseCase$toAsyncState$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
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
                        BaseUseCase.toAsyncState..inlined.map.1.2.this = baseUseCase$toAsyncState$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return BaseUseCase.toAsyncState..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                baseUseCase$toAsyncState$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            baseUseCase$toAsyncState$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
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
                    BaseUseCase.toAsyncState..inlined.map.1.2.this = baseUseCase$toAsyncState$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return BaseUseCase.toAsyncState..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = baseUseCase$toAsyncState$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(baseUseCase$toAsyncState$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                baseUseCase$toAsyncState$$inlined$map$1$2$10.L$0 = null;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.L$1 = null;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.L$2 = null;
                i1 = this.b;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.L$3 = null;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.L$4 = i1;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.L$5 = null;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.L$6 = null;
                v1 = 0;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.I$0 = 0;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.I$1 = 0;
                baseUseCase$toAsyncState$$inlined$map$1$2$10.label = 1;
                object3 = this.c.invoke(object0, baseUseCase$toAsyncState$$inlined$map$1$2$10);
                if(object3 == object2) {
                    return object2;
                }
                break;
            }
            case 1: {
                int v2 = baseUseCase$toAsyncState$$inlined$map$1$2$10.I$0;
                d d1 = (d)baseUseCase$toAsyncState$$inlined$map$1$2$10.L$5;
                i1 = (i)baseUseCase$toAsyncState$$inlined$map$1$2$10.L$4;
                i i2 = (i)baseUseCase$toAsyncState$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState..inlined.map.1.2.1 baseUseCase$toAsyncState$$inlined$map$1$2$12 = (net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState..inlined.map.1.2.1)baseUseCase$toAsyncState$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                v1 = v2;
                object3 = object1;
                break;
            }
            case 2: {
                i i0 = (i)baseUseCase$toAsyncState$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState..inlined.map.1.2.1 baseUseCase$toAsyncState$$inlined$map$1$2$11 = (net.daum.android.cafe.v5.domain.base.BaseUseCase.toAsyncState..inlined.map.1.2.1)baseUseCase$toAsyncState$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Success cafeAsyncState$Success0 = new Success(object3);
        baseUseCase$toAsyncState$$inlined$map$1$2$10.L$0 = null;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.L$1 = null;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.L$2 = null;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.L$3 = null;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.L$4 = null;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.L$5 = null;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.L$6 = null;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.I$0 = v1;
        baseUseCase$toAsyncState$$inlined$map$1$2$10.label = 2;
        return i1.emit(cafeAsyncState$Success0, baseUseCase$toAsyncState$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
    }
}

