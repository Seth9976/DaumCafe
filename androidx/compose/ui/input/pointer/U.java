package androidx.compose.ui.input.pointer;

import androidx.compose.ui.w;

public abstract class u {
    public static final w pointerHoverIcon(w w0, t t0, boolean z) {
        return w0.then(new PointerHoverIconModifierElement(t0, z));
    }

    public static w pointerHoverIcon$default(w w0, t t0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return u.pointerHoverIcon(w0, t0, z);
    }
}

