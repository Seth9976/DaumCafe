package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.o;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;

public abstract class s {
    public static final Void access$unsupportedDirection() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }

    public static final w lazyLayoutBeyondBoundsModifier(w w0, t t0, m m0, boolean z, LayoutDirection layoutDirection0, Orientation orientation0, boolean z1, o o0, int v) {
        if(!z1) {
            ((androidx.compose.runtime.s)o0).startReplaceGroup(0x8F4ED5F9);
            ((androidx.compose.runtime.s)o0).endReplaceGroup();
            return w0;
        }
        ((androidx.compose.runtime.s)o0).startReplaceGroup(0x8F4F3D25);
        int v1 = 0;
        int v2 = ((v & 0x70 ^ 0x30) <= 0x20 || !((androidx.compose.runtime.s)o0).changed(t0)) && (v & 0x30) != 0x20 ? 0 : 1;
        int v3 = ((v & 0x380 ^ 0x180) <= 0x100 || !((androidx.compose.runtime.s)o0).changed(m0)) && (v & 0x180) != 0x100 ? 0 : 1;
        int v4 = ((v & 0x1C00 ^ 0xC00) <= 0x800 || !((androidx.compose.runtime.s)o0).changed(z)) && (v & 0xC00) != 0x800 ? 0 : 1;
        int v5 = ((0xE000 & v ^ 0x6000) <= 0x4000 || !((androidx.compose.runtime.s)o0).changed(layoutDirection0)) && (v & 0x6000) != 0x4000 ? 0 : 1;
        if((0x70000 & v ^ 0x30000) > 0x20000 && ((androidx.compose.runtime.s)o0).changed(orientation0) || (v & 0x30000) == 0x20000) {
            v1 = 1;
        }
        Object object0 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v2 | v3 | v4 | v5 | v1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new r(t0, m0, z, layoutDirection0, orientation0);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object0);
        }
        w0 = w0.then(((r)object0));
        ((androidx.compose.runtime.s)o0).endReplaceGroup();
        return w0;
    }
}

