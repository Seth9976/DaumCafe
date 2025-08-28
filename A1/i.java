package a1;

import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;

public abstract class i {
    public static final a action(String s, U7.a a0, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(0xF188FCFB);
        if((v1 & 1) != 0) {
            s = null;
        }
        if(s == null || s.length() == 0) {
            s = String.valueOf(k.getCurrentCompositeKeyHash(((s)o0), 0));
        }
        a a1 = new h(s, a0);
        ((s)o0).endReplaceableGroup();
        return a1;
    }
}

