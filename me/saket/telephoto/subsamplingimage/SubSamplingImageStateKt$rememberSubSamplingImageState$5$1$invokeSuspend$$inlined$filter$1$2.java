package me.saket.telephoto.subsamplingimage;

import g0.A;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import me.saket.telephoto.subsamplingimage.internal.n;

public final class SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2 implements i {
    public final i b;

    public SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2(i i0) {
        this.b = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2.1 subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10;
        if(d0 instanceof me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2.1) {
            subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10 = (me.saket.telephoto.subsamplingimage.SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2.1)d0;
            int v = subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10.label;
            if((v & 0x80000000) == 0) {
                subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2.this = subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2.this = subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SubSamplingImageStateKt.rememberSubSamplingImageState.5.1.invokeSuspend..inlined.filter.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(((float)n.getMinDimension-ozmzZPI(((A)object0).unbox-impl())) > 0.0f) {
                    subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10.label = 1;
                    if(this.b.emit(object0, subSamplingImageStateKt$rememberSubSamplingImageState$5$1$invokeSuspend$$inlined$filter$1$2$10) == object2) {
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

