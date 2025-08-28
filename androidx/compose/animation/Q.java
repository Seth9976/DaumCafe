package androidx.compose.animation;

import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import kotlin.jvm.internal.s;

public final class q {
    public static final int $stable = 8;
    public final x a;
    public final A b;
    public final z0 c;
    public g0 d;

    public q(x x0, A a0, float f, g0 g00) {
        super();
        this.a = x0;
        this.b = a0;
        this.c = U0.mutableFloatStateOf(f);
        this.d = g00;
    }

    public q(x x0, A a0, float f, g0 g00, int v, s s0) {
        if((v & 4) != 0) {
            f = 0.0f;
        }
        if((v & 8) != 0) {
            g00 = AnimatedContentKt.SizeTransform$default(false, null, 3, null);
        }
        this(x0, a0, f, g00);
    }

    public final A getInitialContentExit() {
        return this.b;
    }

    public final g0 getSizeTransform() {
        return this.d;
    }

    public final x getTargetContentEnter() {
        return this.a;
    }

    public final float getTargetContentZIndex() {
        return this.c.getFloatValue();
    }

    public final void setSizeTransform$animation_release(g0 g00) {
        this.d = g00;
    }

    public final void setTargetContentZIndex(float f) {
        this.c.setFloatValue(f);
    }
}

