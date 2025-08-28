package net.daum.android.cafe.v5.presentation.screen.otable.write;

import U7.a;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.h;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.j;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.k;
import net.daum.android.cafe.v5.domain.usecase.upload.keditor.l;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

public final class OtableWriteViewModel.uploadItems.1.1.1 implements i {
    public final OtableWriteViewModel b;
    public final a c;

    public OtableWriteViewModel.uploadItems.1.1.1(OtableWriteViewModel otableWriteViewModel0, a a0) {
        super();
        this.b = otableWriteViewModel0;
        this.c = a0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((l)object0), d0);
    }

    public final Object emit(l l0, d d0) {
        net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.uploadItems.1.1.1.emit.1 otableWriteViewModel$uploadItems$1$1$1$emit$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.uploadItems.1.1.1.emit.1) {
            otableWriteViewModel$uploadItems$1$1$1$emit$10 = (net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteViewModel.uploadItems.1.1.1.emit.1)d0;
            int v = otableWriteViewModel$uploadItems$1$1$1$emit$10.label;
            if((v & 0x80000000) == 0) {
                otableWriteViewModel$uploadItems$1$1$1$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        OtableWriteViewModel.uploadItems.1.1.1.this = otableWriteViewModel$uploadItems$1$1$10;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return OtableWriteViewModel.uploadItems.1.1.1.this.emit(null, this);
                    }
                };
            }
            else {
                otableWriteViewModel$uploadItems$1$1$1$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            otableWriteViewModel$uploadItems$1$1$1$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    OtableWriteViewModel.uploadItems.1.1.1.this = otableWriteViewModel$uploadItems$1$1$10;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return OtableWriteViewModel.uploadItems.1.1.1.this.emit(null, this);
                }
            };
        }
        Object object0 = otableWriteViewModel$uploadItems$1$1$1$emit$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        OtableWriteViewModel otableWriteViewModel0 = this.b;
        switch(otableWriteViewModel$uploadItems$1$1$1$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(l0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.keditor.i) {
                    e e0 = new e(((net.daum.android.cafe.v5.domain.usecase.upload.keditor.i)l0).getTotalCount(), ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.i)l0).getUploadedCount(), ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.i)l0).getProgress());
                    otableWriteViewModel$uploadItems$1$1$1$emit$10.L$0 = null;
                    otableWriteViewModel$uploadItems$1$1$1$emit$10.label = 1;
                    return otableWriteViewModel0.emit(otableWriteViewModel0.getPostProgressDialogFlow(), e0, otableWriteViewModel$uploadItems$1$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
                }
                if(l0 instanceof j) {
                    return L.INSTANCE;
                }
                if(A.areEqual(l0, k.INSTANCE)) {
                    this.c.invoke();
                    N0 n00 = OtableWriteViewModel.access$getUploadJob$p(otableWriteViewModel0);
                    if(n00 == null) {
                        return L.INSTANCE;
                    }
                    otableWriteViewModel$uploadItems$1$1$1$emit$10.L$0 = null;
                    otableWriteViewModel$uploadItems$1$1$1$emit$10.label = 2;
                    return Q0.cancelAndJoin(n00, otableWriteViewModel$uploadItems$1$1$1$emit$10) == object1 ? object1 : L.INSTANCE;
                }
                if(!(l0 instanceof h)) {
                    throw new NoWhenBranchMatchedException();
                }
                int v1 = ((h)l0).getMessageId();
                E e1 = new E(OcafeError.Companion.message(v1, new Object[0]), null, null, false, 0, 0, 62, null);
                otableWriteViewModel$uploadItems$1$1$1$emit$10.L$0 = null;
                otableWriteViewModel$uploadItems$1$1$1$emit$10.label = 3;
                if(otableWriteViewModel0.emit(otableWriteViewModel0.getShowAlertMessageEvent(), e1, otableWriteViewModel$uploadItems$1$1$1$emit$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                l l1 = (l)otableWriteViewModel$uploadItems$1$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 2: {
                l l2 = (l)otableWriteViewModel$uploadItems$1$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 3: {
                l l3 = (l)otableWriteViewModel$uploadItems$1$1$1$emit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        otableWriteViewModel0.cancelProgress();
        return L.INSTANCE;
    }
}

