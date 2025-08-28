package androidx.compose.foundation.text;

import T.f;
import T.g;
import android.view.KeyEvent;

public abstract class r {
    public static final boolean cancelsTextSelection-ZmokQxo(KeyEvent keyEvent0) {
        return keyEvent0.getKeyCode() == 4 && f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyUp-CS__XNY());
    }

    public static final void showCharacterPalette() {
    }
}

