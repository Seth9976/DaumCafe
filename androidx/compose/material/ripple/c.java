package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.interaction.m;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.s;

public final class c extends Ripple {
    public static final int $stable;

    public c(boolean z, float f, a2 a20, s s0) {
        super(z, f, a20, null);
    }

    @Override  // androidx.compose.material.ripple.Ripple
    public RippleIndicationInstance rememberUpdatedRippleInstance-942rkJo(m m0, boolean z, float f, a2 a20, a2 a21, o o0, int v) {
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x13BE9E37);
        ViewGroup viewGroup0 = q.access$findNearestViewGroup(((View)((androidx.compose.runtime.s)o0).consume(AndroidCompositionLocals_androidKt.getLocalView())));
        int v1 = 0;
        int v2 = ((v & 14 ^ 6) <= 4 || !((androidx.compose.runtime.s)o0).changed(m0)) && (v & 6) != 4 ? 0 : 1;
        if((0x70000 & v ^ 0x30000) > 0x20000 && ((androidx.compose.runtime.s)o0).changed(this) || (v & 0x30000) == 0x20000) {
            v1 = 1;
        }
        boolean z1 = ((androidx.compose.runtime.s)o0).changed(viewGroup0);
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v2 | v1 | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new a(z, f, a20, a21, viewGroup0, null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return (a)object0;
    }
}

