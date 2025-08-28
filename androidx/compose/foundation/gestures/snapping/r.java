package androidx.compose.foundation.gestures.snapping;

import U7.l;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.h;
import androidx.compose.foundation.gestures.J;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public final class r implements b {
    public final e a;

    public r(e e0) {
        super();
        this.a = e0;
    }

    public Object approachAnimation(J j0, float f, float f1, l l0, d d0) {
        Object object0 = androidx.compose.foundation.gestures.snapping.l.access$animateWithTarget(j0, Math.signum(f1) * Math.abs(f), f, h.AnimationState$default(0.0f, f1, 0L, 0L, false, 28, null), this.a, l0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : ((androidx.compose.foundation.gestures.snapping.a)object0);
    }

    @Override  // androidx.compose.foundation.gestures.snapping.b
    public Object approachAnimation(J j0, Object object0, Object object1, l l0, d d0) {
        return this.approachAnimation(j0, ((Number)object0).floatValue(), ((Number)object1).floatValue(), l0, d0);
    }
}

