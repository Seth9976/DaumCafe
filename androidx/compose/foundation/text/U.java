package androidx.compose.foundation.text;

import T.c;
import T.g;
import android.view.KeyEvent;

public final class u implements s {
    public final s a;

    public u(s s0) {
        super();
        this.a = s0;
    }

    @Override  // androidx.compose.foundation.text.s
    public KeyCommand map-ZmokQxo(KeyEvent keyEvent0) {
        KeyCommand keyCommand0 = null;
        if(g.isShiftPressed-ZmokQxo(keyEvent0) && g.isCtrlPressed-ZmokQxo(keyEvent0)) {
            long v = g.getKey-ZmokQxo(keyEvent0);
            G g0 = G.INSTANCE;
            if(c.equals-impl0(v, g0.getDirectionLeft-EK5gGoQ())) {
                return KeyCommand.SELECT_LEFT_WORD == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_LEFT_WORD;
            }
            if(c.equals-impl0(v, g0.getDirectionRight-EK5gGoQ())) {
                return KeyCommand.SELECT_RIGHT_WORD == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_RIGHT_WORD;
            }
            if(c.equals-impl0(v, g0.getDirectionUp-EK5gGoQ())) {
                return KeyCommand.SELECT_PREV_PARAGRAPH == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_PREV_PARAGRAPH;
            }
            if(c.equals-impl0(v, g0.getDirectionDown-EK5gGoQ())) {
                return KeyCommand.SELECT_NEXT_PARAGRAPH == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_NEXT_PARAGRAPH;
            }
        }
        else if(g.isCtrlPressed-ZmokQxo(keyEvent0)) {
            long v1 = g.getKey-ZmokQxo(keyEvent0);
            G g1 = G.INSTANCE;
            if(c.equals-impl0(v1, g1.getDirectionLeft-EK5gGoQ())) {
                return KeyCommand.LEFT_WORD == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.LEFT_WORD;
            }
            if(c.equals-impl0(v1, g1.getDirectionRight-EK5gGoQ())) {
                return KeyCommand.RIGHT_WORD == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.RIGHT_WORD;
            }
            if(c.equals-impl0(v1, g1.getDirectionUp-EK5gGoQ())) {
                return KeyCommand.PREV_PARAGRAPH == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.PREV_PARAGRAPH;
            }
            if(c.equals-impl0(v1, g1.getDirectionDown-EK5gGoQ())) {
                return KeyCommand.NEXT_PARAGRAPH == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.NEXT_PARAGRAPH;
            }
            if(c.equals-impl0(v1, g1.getH-EK5gGoQ())) {
                return KeyCommand.DELETE_PREV_CHAR == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.DELETE_PREV_CHAR;
            }
            if(c.equals-impl0(v1, g1.getDelete-EK5gGoQ())) {
                return KeyCommand.DELETE_NEXT_WORD == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.DELETE_NEXT_WORD;
            }
            if(c.equals-impl0(v1, g1.getBackspace-EK5gGoQ())) {
                return KeyCommand.DELETE_PREV_WORD == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.DELETE_PREV_WORD;
            }
            if(c.equals-impl0(v1, g1.getBackslash-EK5gGoQ())) {
                return KeyCommand.DESELECT == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.DESELECT;
            }
        }
        else if(g.isShiftPressed-ZmokQxo(keyEvent0)) {
            long v2 = g.getKey-ZmokQxo(keyEvent0);
            G g2 = G.INSTANCE;
            if(c.equals-impl0(v2, g2.getMoveHome-EK5gGoQ())) {
                return KeyCommand.SELECT_LINE_LEFT == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_LINE_LEFT;
            }
            if(c.equals-impl0(v2, g2.getMoveEnd-EK5gGoQ())) {
                return KeyCommand.SELECT_LINE_RIGHT == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.SELECT_LINE_RIGHT;
            }
        }
        else if(g.isAltPressed-ZmokQxo(keyEvent0)) {
            long v3 = g.getKey-ZmokQxo(keyEvent0);
            G g3 = G.INSTANCE;
            if(c.equals-impl0(v3, g3.getBackspace-EK5gGoQ())) {
                return KeyCommand.DELETE_FROM_LINE_START == null ? this.a.map-ZmokQxo(keyEvent0) : KeyCommand.DELETE_FROM_LINE_START;
            }
            if(c.equals-impl0(v3, g3.getDelete-EK5gGoQ())) {
                keyCommand0 = KeyCommand.DELETE_TO_LINE_END;
            }
        }
        return keyCommand0 == null ? this.a.map-ZmokQxo(keyEvent0) : keyCommand0;
    }
}

