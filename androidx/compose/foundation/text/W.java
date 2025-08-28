package androidx.compose.foundation.text;

import T.c;
import T.g;
import android.view.KeyEvent;

public final class w implements s {
    @Override  // androidx.compose.foundation.text.s
    public KeyCommand map-ZmokQxo(KeyEvent keyEvent0) {
        KeyCommand keyCommand0 = null;
        if(g.isShiftPressed-ZmokQxo(keyEvent0) && g.isAltPressed-ZmokQxo(keyEvent0)) {
            long v = g.getKey-ZmokQxo(keyEvent0);
            G g0 = G.INSTANCE;
            if(c.equals-impl0(v, g0.getDirectionLeft-EK5gGoQ())) {
                return KeyCommand.SELECT_LINE_LEFT == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_LINE_LEFT;
            }
            if(c.equals-impl0(v, g0.getDirectionRight-EK5gGoQ())) {
                return KeyCommand.SELECT_LINE_RIGHT == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_LINE_RIGHT;
            }
            if(c.equals-impl0(v, g0.getDirectionUp-EK5gGoQ())) {
                return KeyCommand.SELECT_HOME == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_HOME;
            }
            if(c.equals-impl0(v, g0.getDirectionDown-EK5gGoQ())) {
                return KeyCommand.SELECT_END == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_END;
            }
        }
        else if(g.isAltPressed-ZmokQxo(keyEvent0)) {
            long v1 = g.getKey-ZmokQxo(keyEvent0);
            G g1 = G.INSTANCE;
            if(c.equals-impl0(v1, g1.getDirectionLeft-EK5gGoQ())) {
                return KeyCommand.LINE_LEFT == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : KeyCommand.LINE_LEFT;
            }
            if(c.equals-impl0(v1, g1.getDirectionRight-EK5gGoQ())) {
                return KeyCommand.LINE_RIGHT == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : KeyCommand.LINE_RIGHT;
            }
            if(c.equals-impl0(v1, g1.getDirectionUp-EK5gGoQ())) {
                return KeyCommand.HOME == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : KeyCommand.HOME;
            }
            if(c.equals-impl0(v1, g1.getDirectionDown-EK5gGoQ())) {
                keyCommand0 = KeyCommand.END;
            }
        }
        return keyCommand0 == null ? v.getDefaultKeyMapping().map-ZmokQxo(keyEvent0) : keyCommand0;
    }
}

