package androidx.compose.ui.input.key;

import U7.l;
import androidx.compose.ui.w;

public abstract class b {
    public static final w onInterceptKeyBeforeSoftKeyboard(w w0, l l0) {
        return w0.then(new SoftKeyboardInterceptionElement(l0, null));
    }

    public static final w onPreInterceptKeyBeforeSoftKeyboard(w w0, l l0) {
        return w0.then(new SoftKeyboardInterceptionElement(null, l0));
    }
}

