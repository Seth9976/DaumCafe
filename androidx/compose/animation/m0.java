package androidx.compose.animation;

import androidx.compose.animation.core.B;
import androidx.compose.animation.core.z;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;
import kotlin.f;

public abstract class m0 {
    public static final float a;

    static {
        m0.a = 0.015f;
    }

    public static final float getPlatformFlingScrollFriction() {
        return m0.a;
    }

    public static final z rememberSplineBasedDecay(o o0, int v) {
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        boolean z = ((s)o0).changed(e0.getDensity());
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = B.generateDecayAnimationSpec(new l0(e0));
            ((s)o0).updateRememberedValue(object0);
        }
        return (z)object0;
    }

    @f
    public static final z splineBasedDecay(e e0) {
        return k0.splineBasedDecay(e0);
    }
}

