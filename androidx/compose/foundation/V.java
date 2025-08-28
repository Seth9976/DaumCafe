package androidx.compose.foundation;

import T.f;
import T.g;
import T.j;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.l;

public abstract class v {
    public static final long a;

    static {
        v.a = 100L;
    }

    public static final long getTapIndicationDelay() {
        return v.a;
    }

    public static final boolean isClick-ZmokQxo(KeyEvent keyEvent0) {
        if(f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyUp-CS__XNY())) {
            switch(j.getNativeKeyCode-YVgTNJs(g.getKey-ZmokQxo(keyEvent0))) {
                case 23: 
                case 66: 
                case 0xA0: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    public static final boolean isComposeRootInScrollableContainer(androidx.compose.ui.node.j j0) {
        for(ViewParent viewParent0 = l.requireView(j0).getParent(); viewParent0 != null && viewParent0 instanceof ViewGroup; viewParent0 = ((ViewGroup)viewParent0).getParent()) {
            if(((ViewGroup)viewParent0).shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isPress-ZmokQxo(KeyEvent keyEvent0) {
        if(f.equals-impl0(g.getType-ZmokQxo(keyEvent0), f.Companion.getKeyDown-CS__XNY())) {
            switch(j.getNativeKeyCode-YVgTNJs(g.getKey-ZmokQxo(keyEvent0))) {
                case 23: 
                case 66: 
                case 0xA0: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }
}

