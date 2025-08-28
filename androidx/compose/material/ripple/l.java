package androidx.compose.material.ripple;

import U7.a;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.U;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.m;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.node.j;

public abstract class l {
    public static final E0 a;

    static {
        l.a = new E0(15, 0, G.getLinearEasing(), 2, null);
    }

    public static final e access$incomingStateLayerAnimationSpecFor(androidx.compose.foundation.interaction.l l0) {
        e e0 = l.a;
        if(!(l0 instanceof i)) {
            if(l0 instanceof f) {
                return new E0(45, 0, G.getLinearEasing(), 2, null);
            }
            if(l0 instanceof b) {
                return new E0(45, 0, G.getLinearEasing(), 2, null);
            }
        }
        return e0;
    }

    public static final e access$outgoingStateLayerAnimationSpecFor(androidx.compose.foundation.interaction.l l0) {
        e e0 = l.a;
        return !(l0 instanceof i) && !(l0 instanceof f) && l0 instanceof b ? new E0(150, 0, G.getLinearEasing(), 2, null) : e0;
    }

    public static final j createRippleModifierNode-TDGSqEk(m m0, boolean z, float f, i0 i00, a a0) {
        return q.createPlatformRippleNode-TDGSqEk(m0, z, f, i00, a0);
    }

    @kotlin.f
    public static final U rememberRipple-9IZ8Weo(boolean z, float f, long v, o o0, int v1, int v2) {
        int v3 = 1;
        if((v2 & 1) != 0) {
            z = true;
        }
        if((v2 & 2) != 0) {
            f = g0.j.Companion.getUnspecified-D9Ej5fM();
        }
        if((v2 & 4) != 0) {
            v = b0.Companion.getUnspecified-0d7_KjU();
        }
        a2 a20 = N1.rememberUpdatedState(b0.box-impl(v), o0, v1 >> 6 & 14);
        int v4 = ((v1 & 14 ^ 6) <= 4 || !((s)o0).changed(z)) && (v1 & 6) != 4 ? 0 : 1;
        if(((v1 & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(f)) && (v1 & 0x30) != 0x20) {
            v3 = 0;
        }
        Object object0 = ((s)o0).rememberedValue();
        if((v4 | v3) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new c(z, f, a20, null);
            ((s)o0).updateRememberedValue(object0);
        }
        return (c)object0;
    }
}

