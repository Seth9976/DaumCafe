package androidx.compose.ui.graphics;

import O.j;

public abstract class o1 {
    public static final N BlurEffect-3YTHUZs(float f, float f1, int v) {
        return new N(null, f, f1, v, null);
    }

    public static N BlurEffect-3YTHUZs$default(float f, float f1, int v, int v1, Object object0) {
        if((v1 & 4) != 0) {
            v = G1.Companion.getClamp-3opZhB0();
        }
        return o1.BlurEffect-3YTHUZs(f, f1, v);
    }

    public static final K0 OffsetEffect(float f, float f1) {
        return new K0(null, j.Offset(f, f1), null);
    }
}

