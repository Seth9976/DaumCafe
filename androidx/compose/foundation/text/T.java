package androidx.compose.foundation.text;

import T.c;
import T.d;
import T.g;
import U7.l;
import android.view.KeyEvent;

public final class t implements s {
    public final l a;

    public t(l l0) {
        super();
        this.a = l0;
    }

    @Override  // androidx.compose.foundation.text.s
    public KeyCommand map-ZmokQxo(KeyEvent keyEvent0) {
        d d0 = d.box-impl(keyEvent0);
        l l0 = this.a;
        if(((Boolean)l0.invoke(d0)).booleanValue() && g.isShiftPressed-ZmokQxo(keyEvent0)) {
            return c.equals-impl0(g.getKey-ZmokQxo(keyEvent0), G.INSTANCE.getZ-EK5gGoQ()) ? KeyCommand.REDO : null;
        }
        if(((Boolean)l0.invoke(d.box-impl(keyEvent0))).booleanValue()) {
            long v = g.getKey-ZmokQxo(keyEvent0);
            G g0 = G.INSTANCE;
            if((c.equals-impl0(v, g0.getC-EK5gGoQ()) ? true : c.equals-impl0(v, g0.getInsert-EK5gGoQ()))) {
                return KeyCommand.COPY;
            }
            if(c.equals-impl0(v, g0.getV-EK5gGoQ())) {
                return KeyCommand.PASTE;
            }
            if(c.equals-impl0(v, g0.getX-EK5gGoQ())) {
                return KeyCommand.CUT;
            }
            if(c.equals-impl0(v, g0.getA-EK5gGoQ())) {
                return KeyCommand.SELECT_ALL;
            }
            if(c.equals-impl0(v, g0.getY-EK5gGoQ())) {
                return KeyCommand.REDO;
            }
            return c.equals-impl0(v, g0.getZ-EK5gGoQ()) ? KeyCommand.UNDO : null;
        }
        if(!g.isCtrlPressed-ZmokQxo(keyEvent0)) {
            if(g.isShiftPressed-ZmokQxo(keyEvent0)) {
                long v1 = g.getKey-ZmokQxo(keyEvent0);
                G g1 = G.INSTANCE;
                if(c.equals-impl0(v1, g1.getDirectionLeft-EK5gGoQ())) {
                    return KeyCommand.SELECT_LEFT_CHAR;
                }
                if(c.equals-impl0(v1, g1.getDirectionRight-EK5gGoQ())) {
                    return KeyCommand.SELECT_RIGHT_CHAR;
                }
                if(c.equals-impl0(v1, g1.getDirectionUp-EK5gGoQ())) {
                    return KeyCommand.SELECT_UP;
                }
                if(c.equals-impl0(v1, g1.getDirectionDown-EK5gGoQ())) {
                    return KeyCommand.SELECT_DOWN;
                }
                if(c.equals-impl0(v1, g1.getPageUp-EK5gGoQ())) {
                    return KeyCommand.SELECT_PAGE_UP;
                }
                if(c.equals-impl0(v1, g1.getPageDown-EK5gGoQ())) {
                    return KeyCommand.SELECT_PAGE_DOWN;
                }
                if(c.equals-impl0(v1, g1.getMoveHome-EK5gGoQ())) {
                    return KeyCommand.SELECT_LINE_START;
                }
                if(c.equals-impl0(v1, g1.getMoveEnd-EK5gGoQ())) {
                    return KeyCommand.SELECT_LINE_END;
                }
                return c.equals-impl0(v1, g1.getInsert-EK5gGoQ()) ? KeyCommand.PASTE : null;
            }
            long v2 = g.getKey-ZmokQxo(keyEvent0);
            G g2 = G.INSTANCE;
            if(c.equals-impl0(v2, g2.getDirectionLeft-EK5gGoQ())) {
                return KeyCommand.LEFT_CHAR;
            }
            if(c.equals-impl0(v2, g2.getDirectionRight-EK5gGoQ())) {
                return KeyCommand.RIGHT_CHAR;
            }
            if(c.equals-impl0(v2, g2.getDirectionUp-EK5gGoQ())) {
                return KeyCommand.UP;
            }
            if(c.equals-impl0(v2, g2.getDirectionDown-EK5gGoQ())) {
                return KeyCommand.DOWN;
            }
            if(c.equals-impl0(v2, g2.getPageUp-EK5gGoQ())) {
                return KeyCommand.PAGE_UP;
            }
            if(c.equals-impl0(v2, g2.getPageDown-EK5gGoQ())) {
                return KeyCommand.PAGE_DOWN;
            }
            if(c.equals-impl0(v2, g2.getMoveHome-EK5gGoQ())) {
                return KeyCommand.LINE_START;
            }
            if(c.equals-impl0(v2, g2.getMoveEnd-EK5gGoQ())) {
                return KeyCommand.LINE_END;
            }
            if(c.equals-impl0(v2, g2.getEnter-EK5gGoQ())) {
                return KeyCommand.NEW_LINE;
            }
            if(c.equals-impl0(v2, g2.getBackspace-EK5gGoQ())) {
                return KeyCommand.DELETE_PREV_CHAR;
            }
            if(c.equals-impl0(v2, g2.getDelete-EK5gGoQ())) {
                return KeyCommand.DELETE_NEXT_CHAR;
            }
            if(c.equals-impl0(v2, g2.getPaste-EK5gGoQ())) {
                return KeyCommand.PASTE;
            }
            if(c.equals-impl0(v2, g2.getCut-EK5gGoQ())) {
                return KeyCommand.CUT;
            }
            if(c.equals-impl0(v2, g2.getCopy-EK5gGoQ())) {
                return KeyCommand.COPY;
            }
            return c.equals-impl0(v2, g2.getTab-EK5gGoQ()) ? KeyCommand.TAB : null;
        }
        return null;
    }
}

