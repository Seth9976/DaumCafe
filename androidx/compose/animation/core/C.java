package androidx.compose.animation.core;

public final class c {
    public static final int $stable;
    public final g a;
    public final AnimationEndReason b;

    public c(g g0, AnimationEndReason animationEndReason0) {
        super();
        this.a = g0;
        this.b = animationEndReason0;
    }

    public final AnimationEndReason getEndReason() {
        return this.b;
    }

    public final g getEndState() {
        return this.a;
    }

    @Override
    public String toString() {
        return "AnimationResult(endReason=" + this.b + ", endState=" + this.a + ')';
    }
}

