package androidx.activity;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public abstract class FullyDrawnReporterKt {
    public static final Object reportWhenComplete(B b0, l l0, d d0) {
        androidx.activity.FullyDrawnReporterKt.reportWhenComplete.1 fullyDrawnReporterKt$reportWhenComplete$10;
        if(d0 instanceof androidx.activity.FullyDrawnReporterKt.reportWhenComplete.1) {
            fullyDrawnReporterKt$reportWhenComplete$10 = (androidx.activity.FullyDrawnReporterKt.reportWhenComplete.1)d0;
            int v = fullyDrawnReporterKt$reportWhenComplete$10.label;
            if((v & 0x80000000) == 0) {
                fullyDrawnReporterKt$reportWhenComplete$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return FullyDrawnReporterKt.reportWhenComplete(null, null, this);
                    }
                };
            }
            else {
                fullyDrawnReporterKt$reportWhenComplete$10.label = v ^ 0x80000000;
            }
        }
        else {
            fullyDrawnReporterKt$reportWhenComplete$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return FullyDrawnReporterKt.reportWhenComplete(null, null, this);
                }
            };
        }
        Object object0 = fullyDrawnReporterKt$reportWhenComplete$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(fullyDrawnReporterKt$reportWhenComplete$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b0.addReporter();
                if(b0.isFullyDrawnReported()) {
                    return L.INSTANCE;
                }
                try {
                    fullyDrawnReporterKt$reportWhenComplete$10.L$0 = b0;
                    fullyDrawnReporterKt$reportWhenComplete$10.label = 1;
                    if(l0.invoke(fullyDrawnReporterKt$reportWhenComplete$10) == object1) {
                        return object1;
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    b0.removeReporter();
                    throw throwable0;
                }
            }
            case 1: {
                b0 = (B)fullyDrawnReporterKt$reportWhenComplete$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    b0.removeReporter();
                    throw throwable0;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b0.removeReporter();
        return L.INSTANCE;
    }
}

