package net.daum.mf.login.ui.login;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class DaumLoginInfoActivity.setupLoading..inlined.map.1.2 implements i {
    public final i b;

    public DaumLoginInfoActivity.setupLoading..inlined.map.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoading..inlined.map.1.2.1 daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoading..inlined.map.1.2.1) {
            daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10 = (net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoading..inlined.map.1.2.1)d0;
            int v = daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DaumLoginInfoActivity.setupLoading..inlined.map.1.2.this = daumLoginInfoActivity$setupLoading$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginInfoActivity.setupLoading..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DaumLoginInfoActivity.setupLoading..inlined.map.1.2.this = daumLoginInfoActivity$setupLoading$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginInfoActivity.setupLoading..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Boolean boolean0 = O7.a.boxBoolean(net.daum.mf.login.ui.login.i.isLoadingVisible(((h)object0)));
                daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10.label = 1;
                return this.b.emit(boolean0, daumLoginInfoActivity$setupLoading$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

