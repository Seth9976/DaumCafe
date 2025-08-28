package androidx.compose.foundation.layout;

import Z7.B;
import android.graphics.Insets;

public interface h1 {
    public static final g1 Companion;

    static {
        h1.Companion = g1.a;
    }

    Insets adjustInsets(Insets arg1, int arg2);

    long consumedOffsets-MK-Hz9U(long arg1);

    long consumedVelocity-QWom1Mo(long arg1, float arg2);

    default float hideMotion(float f, float f1) {
        return B.coerceAtMost(this.motionOf(f, f1), 0.0f);
    }

    float motionOf(float arg1, float arg2);

    default float showMotion(float f, float f1) {
        return B.coerceAtLeast(this.motionOf(f, f1), 0.0f);
    }

    int valueOf(Insets arg1);
}

