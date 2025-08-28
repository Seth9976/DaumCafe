package androidx.compose.ui.input.rotary;

import U7.l;
import androidx.compose.ui.w;

public abstract class a {
    public static final w onPreRotaryScrollEvent(w w0, l l0) {
        return w0.then(new RotaryInputElement(null, l0));
    }

    public static final w onRotaryScrollEvent(w w0, l l0) {
        return w0.then(new RotaryInputElement(l0, null));
    }
}

