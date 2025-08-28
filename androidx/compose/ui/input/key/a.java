package androidx.compose.ui.input.key;

import U7.l;
import androidx.compose.ui.w;

public abstract class a {
    public static final w onKeyEvent(w w0, l l0) {
        return w0.then(new KeyInputElement(l0, null));
    }

    public static final w onPreviewKeyEvent(w w0, l l0) {
        return w0.then(new KeyInputElement(null, l0));
    }
}

