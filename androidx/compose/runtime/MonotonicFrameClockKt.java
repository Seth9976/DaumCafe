package androidx.compose.runtime;

import U7.l;
import kotlin.coroutines.d;
import kotlin.coroutines.m;

public abstract class MonotonicFrameClockKt {
    public static final u0 getMonotonicFrameClock(m m0) {
        u0 u00 = (u0)m0.get(u0.Key);
        if(u00 == null) {
            throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        }
        return u00;
    }

    public static void getMonotonicFrameClock$annotations(m m0) {
    }

    public static final Object withFrameMillis(l l0, d d0) {
        return MonotonicFrameClockKt.getMonotonicFrameClock(d0.getContext()).withFrameNanos(new androidx.compose.runtime.MonotonicFrameClockKt.withFrameMillis.2(l0), d0);
    }

    public static final Object withFrameMillis(u0 u00, l l0, d d0) {
        return u00.withFrameNanos(new l(l0) {
            final l $onFrame;

            {
                this.$onFrame = l0;
                super(1);
            }

            public final Object invoke(long v) {
                return this.$onFrame.invoke(((long)(v / 1000000L)));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Number)object0).longValue());
            }
        }, d0);
    }

    public static final Object withFrameNanos(l l0, d d0) {
        return MonotonicFrameClockKt.getMonotonicFrameClock(d0.getContext()).withFrameNanos(l0, d0);
    }
}

