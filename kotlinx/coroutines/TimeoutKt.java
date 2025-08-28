package kotlinx.coroutines;

import G8.b;
import O7.f;
import U7.p;
import androidx.compose.ui.contentcapture.a;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;

public abstract class TimeoutKt {
    public static final TimeoutCancellationException TimeoutCancellationException(long v, e0 e00, N0 n00) {
        return new TimeoutCancellationException(a.j(v, "Timed out waiting for ", " ms"), n00);
    }

    public static final Object withTimeout(long v, p p0, d d0) {
        if(v <= 0L) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        y1 y10 = new y1(v, d0);
        e0 e00 = DelayKt.getDelay(y10.uCont.getContext());
        m m0 = y10.getContext();
        Q0.disposeOnCompletion(y10, e00.invokeOnTimeout(y10.time, y10, m0));
        Object object0 = b.startUndispatchedOrReturnIgnoreTimeout(y10, y10, p0);
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object withTimeout-KLykuaI(long v, p p0, d d0) {
        return TimeoutKt.withTimeout(DelayKt.toDelayMillis-LRDsOJo(v), p0, d0);
    }

    public static final Object withTimeoutOrNull(long v, p p0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        Object object2;
        kotlinx.coroutines.TimeoutKt.withTimeoutOrNull.1 timeoutKt$withTimeoutOrNull$10;
        if(d0 instanceof kotlinx.coroutines.TimeoutKt.withTimeoutOrNull.1) {
            timeoutKt$withTimeoutOrNull$10 = (kotlinx.coroutines.TimeoutKt.withTimeoutOrNull.1)d0;
            int v1 = timeoutKt$withTimeoutOrNull$10.label;
            if((v1 & 0x80000000) == 0) {
                timeoutKt$withTimeoutOrNull$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TimeoutKt.withTimeoutOrNull(0L, null, this);
                    }
                };
            }
            else {
                timeoutKt$withTimeoutOrNull$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            timeoutKt$withTimeoutOrNull$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TimeoutKt.withTimeoutOrNull(0L, null, this);
                }
            };
        }
        Object object0 = timeoutKt$withTimeoutOrNull$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(timeoutKt$withTimeoutOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(v <= 0L) {
                    return null;
                }
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                try {
                    timeoutKt$withTimeoutOrNull$10.L$0 = p0;
                    timeoutKt$withTimeoutOrNull$10.L$1 = ref$ObjectRef0;
                    timeoutKt$withTimeoutOrNull$10.J$0 = v;
                    timeoutKt$withTimeoutOrNull$10.label = 1;
                    y1 y10 = new y1(v, timeoutKt$withTimeoutOrNull$10);
                    ref$ObjectRef0.element = y10;
                    try {
                        Q0.disposeOnCompletion(y10, DelayKt.getDelay(y10.uCont.getContext()).invokeOnTimeout(y10.time, y10, y10.getContext()));
                        object2 = b.startUndispatchedOrReturnIgnoreTimeout(y10, y10, p0);
                    }
                    catch(TimeoutCancellationException timeoutCancellationException1) {
                        timeoutCancellationException0 = timeoutCancellationException1;
                        ref$ObjectRef1 = ref$ObjectRef0;
                        goto label_41;
                    }
                    if(object2 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
                        f.probeCoroutineSuspended(timeoutKt$withTimeoutOrNull$10);
                        return object2 == object1 ? object1 : object2;
                    }
                    return object2 == object1 ? object1 : object2;
                }
                catch(TimeoutCancellationException timeoutCancellationException0) {
                }
                ref$ObjectRef1 = ref$ObjectRef0;
                goto label_41;
            }
            case 1: {
                ref$ObjectRef1 = (Ref.ObjectRef)timeoutKt$withTimeoutOrNull$10.L$1;
                p p1 = (p)timeoutKt$withTimeoutOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return object0;
                }
                catch(TimeoutCancellationException timeoutCancellationException0) {
                }
            label_41:
                if(timeoutCancellationException0.coroutine != ref$ObjectRef1.element) {
                    throw timeoutCancellationException0;
                }
                return null;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final Object withTimeoutOrNull-KLykuaI(long v, p p0, d d0) {
        return TimeoutKt.withTimeoutOrNull(DelayKt.toDelayMillis-LRDsOJo(v), p0, d0);
    }
}

