package androidx.compose.ui.focus;

import U7.l;
import androidx.compose.ui.w;

public abstract class b {
    public static final w onFocusChanged(w w0, l l0) {
        return w0.then(new FocusChangedElement(l0));
    }
}

