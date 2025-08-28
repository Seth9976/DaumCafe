package kotlinx.coroutines;

import O7.f;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.r;
import kotlin.time.DurationUnit;
import kotlin.time.i;

public abstract class DelayKt {
    public static final Object awaitCancellation(d d0) {
        kotlinx.coroutines.DelayKt.awaitCancellation.1 delayKt$awaitCancellation$10;
        if(d0 instanceof kotlinx.coroutines.DelayKt.awaitCancellation.1) {
            delayKt$awaitCancellation$10 = (kotlinx.coroutines.DelayKt.awaitCancellation.1)d0;
            int v = delayKt$awaitCancellation$10.label;
            if((v & 0x80000000) == 0) {
                delayKt$awaitCancellation$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DelayKt.awaitCancellation(this);
                    }
                };
            }
            else {
                delayKt$awaitCancellation$10.label = v ^ 0x80000000;
            }
        }
        else {
            delayKt$awaitCancellation$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DelayKt.awaitCancellation(this);
                }
            };
        }
        Object object0 = delayKt$awaitCancellation$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(delayKt$awaitCancellation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                delayKt$awaitCancellation$10.label = 1;
                s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(delayKt$awaitCancellation$10), 1);
                s0.initCancellability();
                Object object2 = s0.getResult();
                if(object2 == a.getCOROUTINE_SUSPENDED()) {
                    f.probeCoroutineSuspended(delayKt$awaitCancellation$10);
                }
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new KotlinNothingValueException();
    }

    public static final Object delay(long v, d d0) {
        if(v <= 0L) {
            return L.INSTANCE;
        }
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        if(v < 0x7FFFFFFFFFFFFFFFL) {
            DelayKt.getDelay(s0.getContext()).scheduleResumeAfterDelay(v, s0);
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object delay-VtjQ1oo(long v, d d0) {
        Object object0 = DelayKt.delay(DelayKt.toDelayMillis-LRDsOJo(v), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final e0 getDelay(m m0) {
        k k0 = m0.get(g.Key);
        e0 e00 = k0 instanceof e0 ? ((e0)k0) : null;
        return e00 == null ? a0.getDefaultDelay() : e00;
    }

    // 去混淆评级： 低(30)
    public static final long toDelayMillis-LRDsOJo(long v) {
        return kotlin.time.g.isPositive-impl(v) ? kotlin.time.g.getInWholeMilliseconds-impl(kotlin.time.g.plus-LRDsOJo(v, i.toDuration(0xF423FL, DurationUnit.NANOSECONDS))) : 0L;
    }
}

