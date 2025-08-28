package net.daum.mf.login.ui.login;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2 implements i {
    public final i b;

    public DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2.1 daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10;
        if(d0 instanceof net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2.1) {
            daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10 = (net.daum.mf.login.ui.login.DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2.1)d0;
            int v = daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10.label;
            if((v & 0x80000000) == 0) {
                daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2.this = daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2.this.emit(null, this);
                    }
                };
            }
            else {
                daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2.this = daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DaumLoginInfoActivity.setupLoginInfo..inlined.filterIsInstance.2.2.this.emit(null, this);
                }
            };
        }
        Object object1 = daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(object0 instanceof g) {
                    daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10.label = 1;
                    if(this.b.emit(object0, daumLoginInfoActivity$setupLoginInfo$$inlined$filterIsInstance$2$2$10) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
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

