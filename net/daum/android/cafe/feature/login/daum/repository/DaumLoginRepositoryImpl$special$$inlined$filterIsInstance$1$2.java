package net.daum.android.cafe.feature.login.daum.repository;

import Yb.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2 implements i {
    public final i b;

    public DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.1 daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10;
        if(d0 instanceof net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.1) {
            daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10 = (net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.1)d0;
            int v = daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.this = daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.this = daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(object0 instanceof c) {
                    daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.L$0 = null;
                    daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.L$1 = null;
                    daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.L$2 = null;
                    daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.L$3 = null;
                    daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.I$0 = 0;
                    daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.label = 1;
                    if(this.b.emit(object0, daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                i i0 = (i)daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.L$3;
                net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.1 daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$11 = (net.daum.android.cafe.feature.login.daum.repository.DaumLoginRepositoryImpl.special..inlined.filterIsInstance.1.2.1)daumLoginRepositoryImpl$special$$inlined$filterIsInstance$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

