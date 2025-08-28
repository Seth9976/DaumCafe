package androidx.compose.foundation.text.input.internal;

import T.g;
import T.j;
import android.view.KeyEvent;

public abstract class s0 {
    public static final boolean access$isKeyCode-YhN2O0w(KeyEvent keyEvent0, int v) {
        return j.getNativeKeyCode-YVgTNJs(g.getKey-ZmokQxo(keyEvent0)) == v;
    }

    public static final TextFieldKeyEventHandler createTextFieldKeyEventHandler() {
        return new b();
    }

    public static final boolean isFromSoftKeyboard-ZmokQxo(KeyEvent keyEvent0) {
        return (keyEvent0.getFlags() & 2) == 2;
    }
}

