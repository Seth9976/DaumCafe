package androidx.compose.foundation.lazy.layout;

import U7.a;
import androidx.collection.d0;
import androidx.collection.u0;

public final class o0 {
    public static final int $stable = 8;
    public final d0 a;
    public final d0 b;
    public long c;
    public long d;

    public o0() {
        super();
        this.a = u0.mutableObjectLongMapOf();
        this.b = u0.mutableObjectLongMapOf();
    }

    public static final long access$calculateAverageTime(o0 o00, long v, long v1) {
        o00.getClass();
        return v1 == 0L ? v : v / 4L + v1 / 4L * 3L;
    }

    public final long getAverageCompositionTimeNanos() {
        return this.c;
    }

    public final d0 getAverageCompositionTimeNanosByContentType() {
        return this.a;
    }

    public final long getAverageMeasureTimeNanos() {
        return this.d;
    }

    public final d0 getAverageMeasureTimeNanosByContentType() {
        return this.b;
    }

    public final void recordCompositionTiming$foundation_release(Object object0, a a0) {
        a0.invoke();
        if(object0 != null) {
            this.getAverageCompositionTimeNanosByContentType().set(object0, o0.access$calculateAverageTime(this, 0L, this.getAverageCompositionTimeNanosByContentType().getOrDefault(object0, 0L)));
        }
        this.c = o0.access$calculateAverageTime(this, 0L, this.getAverageCompositionTimeNanos());
    }

    public final void recordMeasureTiming$foundation_release(Object object0, a a0) {
        a0.invoke();
        if(object0 != null) {
            this.getAverageMeasureTimeNanosByContentType().set(object0, o0.access$calculateAverageTime(this, 0L, this.getAverageMeasureTimeNanosByContentType().getOrDefault(object0, 0L)));
        }
        this.d = o0.access$calculateAverageTime(this, 0L, this.getAverageMeasureTimeNanos());
    }
}

