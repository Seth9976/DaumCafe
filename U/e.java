package U;

import O.i;
import W.a;
import androidx.compose.ui.input.pointer.util.VelocityTracker1D.Strategy;
import g0.J;
import g0.K;

public final class e {
    public static final int $stable = 8;
    public final d a;
    public final d b;
    public long c;
    public long d;

    public e() {
        super();
        VelocityTracker1D.Strategy velocityTracker1D$Strategy0 = f.getVelocityTrackerStrategyUseImpulse() ? VelocityTracker1D.Strategy.Impulse : VelocityTracker1D.Strategy.Lsq2;
        this.a = new d(false, velocityTracker1D$Strategy0, 1, null);
        this.b = new d(false, velocityTracker1D$Strategy0, 1, null);
        this.c = i.Companion.getZero-F1C5BW0();
    }

    public final void addPosition-Uv8p0NA(long v, long v1) {
        this.a.addDataPoint(v, i.getX-impl(v1));
        this.b.addDataPoint(v, i.getY-impl(v1));
    }

    public final long calculateVelocity-9UxMQ8M() {
        return this.calculateVelocity-AH228Gc(K.Velocity(3.402823E+38f, 3.402823E+38f));
    }

    public final long calculateVelocity-AH228Gc(long v) {
        if(J.getX-impl(v) <= 0.0f || J.getY-impl(v) <= 0.0f) {
            a.throwIllegalStateException(("maximumVelocity should be a positive value. You specified=" + J.toString-impl(v)));
        }
        return K.Velocity(this.a.calculateVelocity(J.getX-impl(v)), this.b.calculateVelocity(J.getY-impl(v)));
    }

    public final long getCurrentPointerPositionAccumulator-F1C5BW0$ui_release() {
        return this.c;
    }

    public final long getLastMoveEventTimeStamp$ui_release() {
        return this.d;
    }

    public final void resetTracking() {
        this.a.resetTracking();
        this.b.resetTracking();
        this.d = 0L;
    }

    public final void setCurrentPointerPositionAccumulator-k-4lQ0M$ui_release(long v) {
        this.c = v;
    }

    public final void setLastMoveEventTimeStamp$ui_release(long v) {
        this.d = v;
    }
}

