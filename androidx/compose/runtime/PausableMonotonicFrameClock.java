package androidx.compose.runtime;

import U7.p;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.r;

public final class PausableMonotonicFrameClock implements u0 {
    public static final int $stable = 8;
    public final u0 b;
    public final Latch c;

    public PausableMonotonicFrameClock(u0 u00) {
        super();
        this.b = u00;
        this.c = new Latch();
    }

    @Override  // androidx.compose.runtime.u0
    public Object fold(Object object0, p p0) {
        return s0.fold(this, object0, p0);
    }

    @Override  // androidx.compose.runtime.u0
    public k get(l l0) {
        return s0.get(this, l0);
    }

    @Override  // androidx.compose.runtime.u0
    public l getKey() {
        return u0.super.getKey();
    }

    public final boolean isPaused() {
        return !this.c.isOpen();
    }

    @Override  // androidx.compose.runtime.u0
    public m minusKey(l l0) {
        return s0.minusKey(this, l0);
    }

    public final void pause() {
        this.c.closeLatch();
    }

    @Override  // androidx.compose.runtime.u0
    public m plus(m m0) {
        return s0.plus(this, m0);
    }

    public final void resume() {
        this.c.openLatch();
    }

    @Override  // androidx.compose.runtime.u0
    public Object withFrameNanos(U7.l l0, d d0) {
        PausableMonotonicFrameClock pausableMonotonicFrameClock0;
        androidx.compose.runtime.PausableMonotonicFrameClock.withFrameNanos.1 pausableMonotonicFrameClock$withFrameNanos$10;
        if(d0 instanceof androidx.compose.runtime.PausableMonotonicFrameClock.withFrameNanos.1) {
            pausableMonotonicFrameClock$withFrameNanos$10 = (androidx.compose.runtime.PausableMonotonicFrameClock.withFrameNanos.1)d0;
            int v = pausableMonotonicFrameClock$withFrameNanos$10.label;
            if((v & 0x80000000) == 0) {
                pausableMonotonicFrameClock$withFrameNanos$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        PausableMonotonicFrameClock.this = pausableMonotonicFrameClock0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PausableMonotonicFrameClock.this.withFrameNanos(null, this);
                    }
                };
            }
            else {
                pausableMonotonicFrameClock$withFrameNanos$10.label = v ^ 0x80000000;
            }
        }
        else {
            pausableMonotonicFrameClock$withFrameNanos$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    PausableMonotonicFrameClock.this = pausableMonotonicFrameClock0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PausableMonotonicFrameClock.this.withFrameNanos(null, this);
                }
            };
        }
        Object object0 = pausableMonotonicFrameClock$withFrameNanos$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(pausableMonotonicFrameClock$withFrameNanos$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pausableMonotonicFrameClock$withFrameNanos$10.L$0 = this;
                pausableMonotonicFrameClock$withFrameNanos$10.L$1 = l0;
                pausableMonotonicFrameClock$withFrameNanos$10.label = 1;
                if(this.c.await(pausableMonotonicFrameClock$withFrameNanos$10) == object1) {
                    return object1;
                }
                pausableMonotonicFrameClock0 = this;
                break;
            }
            case 1: {
                l0 = (U7.l)pausableMonotonicFrameClock$withFrameNanos$10.L$1;
                pausableMonotonicFrameClock0 = (PausableMonotonicFrameClock)pausableMonotonicFrameClock$withFrameNanos$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        pausableMonotonicFrameClock$withFrameNanos$10.L$0 = null;
        pausableMonotonicFrameClock$withFrameNanos$10.L$1 = null;
        pausableMonotonicFrameClock$withFrameNanos$10.label = 2;
        object0 = pausableMonotonicFrameClock0.b.withFrameNanos(l0, pausableMonotonicFrameClock$withFrameNanos$10);
        return object0 == object1 ? object1 : object0;
    }
}

