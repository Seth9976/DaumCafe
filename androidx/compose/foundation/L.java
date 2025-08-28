package androidx.compose.foundation;

import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.o0;
import androidx.compose.ui.w;

public abstract class l {
    public static final f0 MarqueeSpacing-0680j_4(float f) {
        return new k(f, 0);
    }

    public static final e access$createMarqueeAnimationSpec-Z4HSEVQ(int v, float f, int v1, int v2, float f1, g0.e e0) {
        E0 e00 = f.tween(((int)(((float)Math.ceil(f / (Math.abs(e0.toPx-0680j_4(f1)) / 1000.0f))))), v2, G.getLinearEasing());
        long v3 = o0.constructor-impl$default(v1 - v2, 0, 2, null);
        return v == 0x7FFFFFFF ? f.infiniteRepeatable-9IiC70o$default(e00, null, v3, 2, null) : f.repeatable-91I0pcU$default(v, e00, null, v3, 4, null);
    }

    public static final w basicMarquee-1Mj1MLw(w w0, int v, int v1, int v2, int v3, f0 f00, float f) {
        return w0.then(new MarqueeModifierElement(v, v1, v2, v3, f00, f, null));
    }

    public static w basicMarquee-1Mj1MLw$default(w w0, int v, int v1, int v2, int v3, f0 f00, float f, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = 3;
        }
        if((v4 & 2) != 0) {
            v1 = b0.Companion.getImmediately-ZbEOnfQ();
        }
        if((v4 & 4) != 0) {
            v2 = 1200;
        }
        if((v4 & 8) != 0) {
            v3 = b0.equals-impl0(v1, b0.Companion.getImmediately-ZbEOnfQ()) ? v2 : 0;
        }
        if((v4 & 16) != 0) {
            f00 = c0.INSTANCE.getSpacing();
        }
        if((v4 & 0x20) != 0) {
            f = c0.INSTANCE.getVelocity-D9Ej5fM();
        }
        return l.basicMarquee-1Mj1MLw(w0, v, v1, v2, v3, f00, f);
    }
}

