package androidx.compose.ui.input.pointer;

import O.i;
import O.r;
import g0.A;
import kotlin.f;

public abstract class n {
    // 去混淆评级： 低(20)
    public static final long a(y y0, boolean z) {
        return z || !y0.isConsumed() ? i.minus-MK-Hz9U(y0.getPosition-F1C5BW0(), y0.getPreviousPosition-F1C5BW0()) : i.Companion.getZero-F1C5BW0();
    }

    @f
    public static final boolean anyChangeConsumed(y y0) {
        return y0.isConsumed();
    }

    // 去混淆评级： 低(30)
    public static final boolean changedToDown(y y0) {
        return !y0.isConsumed() && !y0.getPreviousPressed() && y0.getPressed();
    }

    // 去混淆评级： 低(20)
    public static final boolean changedToDownIgnoreConsumed(y y0) {
        return !y0.getPreviousPressed() && y0.getPressed();
    }

    // 去混淆评级： 低(30)
    public static final boolean changedToUp(y y0) {
        return !y0.isConsumed() && y0.getPreviousPressed() && !y0.getPressed();
    }

    // 去混淆评级： 低(20)
    public static final boolean changedToUpIgnoreConsumed(y y0) {
        return y0.getPreviousPressed() && !y0.getPressed();
    }

    @f
    public static final void consumeAllChanges(y y0) {
        y0.consume();
    }

    @f
    public static final void consumeDownChange(y y0) {
        if(y0.getPressed() != y0.getPreviousPressed()) {
            y0.consume();
        }
    }

    @f
    public static final void consumePositionChange(y y0) {
        if(!i.equals-impl0(n.positionChange(y0), i.Companion.getZero-F1C5BW0())) {
            y0.consume();
        }
    }

    @f
    public static final boolean isOutOfBounds-O0kMr_c(y y0, long v) {
        long v1 = y0.getPosition-F1C5BW0();
        float f = i.getX-impl(v1);
        float f1 = i.getY-impl(v1);
        return f < 0.0f || f > ((float)A.getWidth-impl(v)) || f1 < 0.0f || f1 > ((float)A.getHeight-impl(v));
    }

    public static final boolean isOutOfBounds-jwHxaWs(y y0, long v, long v1) {
        if(!M.equals-impl0(y0.getType-T8wyACA(), M.Companion.getTouch-T8wyACA())) {
            return n.isOutOfBounds-O0kMr_c(y0, v);
        }
        long v2 = y0.getPosition-F1C5BW0();
        float f = i.getX-impl(v2);
        float f1 = i.getY-impl(v2);
        return f < -r.getWidth-impl(v1) || f > r.getWidth-impl(v1) + ((float)A.getWidth-impl(v)) || f1 < -r.getHeight-impl(v1) || f1 > r.getHeight-impl(v1) + ((float)A.getHeight-impl(v));
    }

    public static final long positionChange(y y0) {
        return n.a(y0, false);
    }

    @f
    public static final boolean positionChangeConsumed(y y0) {
        return y0.isConsumed();
    }

    public static final long positionChangeIgnoreConsumed(y y0) {
        return n.a(y0, true);
    }

    public static final boolean positionChanged(y y0) {
        return !i.equals-impl0(n.a(y0, false), i.Companion.getZero-F1C5BW0());
    }

    public static final boolean positionChangedIgnoreConsumed(y y0) {
        return !i.equals-impl0(n.a(y0, true), i.Companion.getZero-F1C5BW0());
    }
}

