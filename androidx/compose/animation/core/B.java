package androidx.compose.animation.core;

public interface b {
    static boolean access$isFinishedFromNanos$jd(b b0, long v) {
        return b0.super.isFinishedFromNanos(v);
    }

    long getDurationNanos();

    Object getTargetValue();

    F0 getTypeConverter();

    Object getValueFromNanos(long arg1);

    m getVelocityVectorFromNanos(long arg1);

    default boolean isFinishedFromNanos(long v) {
        return v >= this.getDurationNanos();
    }

    boolean isInfinite();
}

