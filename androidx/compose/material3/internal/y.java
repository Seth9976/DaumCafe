package androidx.compose.material3.internal;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.E0;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.x;
import androidx.compose.foundation.interaction.l;
import g0.j;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;

public abstract class y {
    public static final E0 a;
    public static final E0 b;
    public static final E0 c;

    static {
        x x0 = new x(0.4f, 0.0f, 0.6f, 1.0f);
        y.a = new E0(120, 0, G.getFastOutSlowInEasing(), 2, null);
        y.b = new E0(150, 0, x0, 2, null);
        y.c = new E0(120, 0, x0, 2, null);
    }

    public static final E0 access$getDefaultIncomingSpec$p() {
        return y.a;
    }

    public static final E0 access$getDefaultOutgoingSpec$p() {
        return y.b;
    }

    public static final E0 access$getHoveredOutgoingSpec$p() {
        return y.c;
    }

    public static final Object animateElevation-rAjV9yQ(Animatable animatable0, float f, l l0, l l1, d d0) {
        e e0;
        if(l1 == null) {
            e0 = l0 == null ? null : androidx.compose.material3.internal.x.INSTANCE.outgoingAnimationSpecForInteraction(l0);
        }
        else {
            e0 = androidx.compose.material3.internal.x.INSTANCE.incomingAnimationSpecForInteraction(l1);
        }
        if(e0 != null) {
            Object object0 = Animatable.animateTo$default(animatable0, j.box-impl(f), e0, null, null, d0, 12, null);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        Object object1 = animatable0.snapTo(j.box-impl(f), d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public static Object animateElevation-rAjV9yQ$default(Animatable animatable0, float f, l l0, l l1, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = null;
        }
        if((v & 4) != 0) {
            l1 = null;
        }
        return y.animateElevation-rAjV9yQ(animatable0, f, l0, l1, d0);
    }
}

