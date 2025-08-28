package a1;

import U7.a;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.y;

public abstract class b {
    public static final int NoRippleOverride;

    public static final y clickable(y y0, int v, a a0, o o0, int v1, int v2) {
        ((s)o0).startReplaceableGroup(0x3D7E2F8);
        if((v2 & 1) != 0) {
            v = 0;
        }
        y y1 = y0.then(new c(i.action(null, a0, ((s)o0), v1 >> 3 & 0x70, 1), v));
        ((s)o0).endReplaceableGroup();
        return y1;
    }

    public static final y clickable(y y0, a a0, o o0, int v) {
        ((s)o0).startReplaceableGroup(0xD321017B);
        y y1 = y0.then(new c(i.action(null, a0, ((s)o0), v & 0x70, 1), 0, 2, null));
        ((s)o0).endReplaceableGroup();
        return y1;
    }

    public static final y clickable(y y0, a1.a a0) {
        return y0.then(new c(a0, 0, 2, null));
    }

    public static final y clickable(y y0, a1.a a0, int v) {
        return y0.then(new c(a0, v));
    }

    public static final y clickable(y y0, String s, int v, a a0, o o0, int v1, int v2) {
        ((s)o0).startReplaceableGroup(0xB529B97D);
        if((v2 & 1) != 0) {
            s = null;
        }
        if((v2 & 2) != 0) {
            v = 0;
        }
        y y1 = y0.then(new c(i.action(s, a0, ((s)o0), v1 >> 6 & 0x70 | v1 >> 3 & 14, 0), v));
        ((s)o0).endReplaceableGroup();
        return y1;
    }

    public static y clickable$default(y y0, a1.a a0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        return b.clickable(y0, a0, v);
    }
}

