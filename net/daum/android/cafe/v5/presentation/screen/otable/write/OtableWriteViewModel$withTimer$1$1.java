package net.daum.android.cafe.v5.presentation.screen.otable.write;

import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.usecase.k;
import net.daum.android.cafe.v5.domain.usecase.l;
import net.daum.android.cafe.v5.domain.usecase.m;

public final class OtableWriteViewModel.withTimer.1.1 implements i {
    public final OtableWriteViewModel b;
    public final y c;

    public OtableWriteViewModel.withTimer.1.1(OtableWriteViewModel otableWriteViewModel0, y y0) {
        super();
        this.b = otableWriteViewModel0;
        this.c = y0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((m)object0), d0);
    }

    public final Object emit(m m0, d d0) {
        net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.withTimer.1.1.emit.1 otableWriteViewModel$withTimer$1$1$emit$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.withTimer.1.1.emit.1) {
            otableWriteViewModel$withTimer$1$1$emit$10 = (net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.withTimer.1.1.emit.1)d0;
            int v = otableWriteViewModel$withTimer$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                otableWriteViewModel$withTimer$1$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        OtableWriteViewModel.withTimer.1.1.this = otableWriteViewModel$withTimer$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OtableWriteViewModel.withTimer.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                otableWriteViewModel$withTimer$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            otableWriteViewModel$withTimer$1$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    OtableWriteViewModel.withTimer.1.1.this = otableWriteViewModel$withTimer$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OtableWriteViewModel.withTimer.1.1.this.emit(null, this);
                }
            };
        }
        Object object0 = otableWriteViewModel$withTimer$1$1$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(otableWriteViewModel$withTimer$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                OtableWriteViewModel otableWriteViewModel0 = this.b;
                if(m0 instanceof l) {
                    net.daum.android.cafe.v5.presentation.screen.otable.write.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.write.d(((l)m0).getPercentage());
                    otableWriteViewModel$withTimer$1$1$emit$10.L$0 = null;
                    otableWriteViewModel$withTimer$1$1$emit$10.label = 1;
                    return otableWriteViewModel0.emit(otableWriteViewModel0.getPostProgressDialogFlow(), d1, otableWriteViewModel$withTimer$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
                }
                if(!(m0 instanceof k)) {
                    throw new NoWhenBranchMatchedException();
                }
                otableWriteViewModel$withTimer$1$1$emit$10.L$0 = m0;
                otableWriteViewModel$withTimer$1$1$emit$10.label = 2;
                if(otableWriteViewModel0.emit(otableWriteViewModel0.getPostProgressDialogFlow(), c.INSTANCE, otableWriteViewModel$withTimer$1$1$emit$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                m m1 = (m)otableWriteViewModel$withTimer$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 2: {
                m0 = (m)otableWriteViewModel$withTimer$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object2 = ((k)m0).getResult();
        this.c.trySend-JP2dKIU(object2);
        return L.INSTANCE;
    }
}

