package androidx.compose.animation.core;

public final class g0 {
    public static final int $stable = 8;
    public long a;
    public I0 b;
    public boolean c;
    public float d;
    public i e;
    public i f;
    public long g;
    public long h;

    public g0() {
        super();
        this.e = new i(0.0f);
    }

    public final I0 getAnimationSpec() {
        return this.b;
    }

    public final long getAnimationSpecDuration() {
        return this.h;
    }

    public final long getDurationNanos() {
        return this.g;
    }

    public final i getInitialVelocity() {
        return this.f;
    }

    public final long getProgressNanos() {
        return this.a;
    }

    public final i getStart() {
        return this.e;
    }

    public final float getValue() {
        return this.d;
    }

    public final boolean isComplete() {
        return this.c;
    }

    public final void setAnimationSpec(I0 i00) {
        this.b = i00;
    }

    public final void setAnimationSpecDuration(long v) {
        this.h = v;
    }

    public final void setComplete(boolean z) {
        this.c = z;
    }

    public final void setDurationNanos(long v) {
        this.g = v;
    }

    public final void setInitialVelocity(i i0) {
        this.f = i0;
    }

    public final void setProgressNanos(long v) {
        this.a = v;
    }

    public final void setStart(i i0) {
        this.e = i0;
    }

    public final void setValue(float f) {
        this.d = f;
    }

    @Override
    public String toString() {
        return "progress nanos: " + this.a + ", animationSpec: " + this.b + ", isComplete: " + this.c + ", value: " + this.d + ", start: " + this.e + ", initialVelocity: " + this.f + ", durationNanos: " + this.g + ", animationSpecDuration: " + this.h;
    }
}

