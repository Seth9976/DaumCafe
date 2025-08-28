package androidx.compose.foundation.layout;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.CompositionLocalsKt;
import g0.e;

public abstract class t1 {
    public static final p1 WindowInsets(int v, int v1, int v2, int v3) {
        return new i0(v, v1, v2, v3);
    }

    public static p1 WindowInsets$default(int v, int v1, int v2, int v3, int v4, Object object0) {
        if((v4 & 1) != 0) {
            v = 0;
        }
        if((v4 & 2) != 0) {
            v1 = 0;
        }
        if((v4 & 4) != 0) {
            v2 = 0;
        }
        if((v4 & 8) != 0) {
            v3 = 0;
        }
        return t1.WindowInsets(v, v1, v2, v3);
    }

    public static final p1 WindowInsets-a9UjIt4(float f, float f1, float f2, float f3) {
        return new h0(f, f1, f2, f3, null);
    }

    public static p1 WindowInsets-a9UjIt4$default(float f, float f1, float f2, float f3, int v, Object object0) {
        if((v & 1) != 0) {
            f = 0.0f;
        }
        if((v & 2) != 0) {
            f1 = 0.0f;
        }
        if((v & 4) != 0) {
            f2 = 0.0f;
        }
        if((v & 8) != 0) {
            f3 = 0.0f;
        }
        return t1.WindowInsets-a9UjIt4(f, f1, f2, f3);
    }

    public static final p1 add(p1 p10, p1 p11) {
        return new a(p10, p11);
    }

    public static final p1 asInsets(O0 o00) {
        return new R0(o00);
    }

    public static final O0 asPaddingValues(p1 p10, o o0, int v) {
        return new G0(p10, ((e)((s)o0).consume(CompositionLocalsKt.getLocalDensity())));
    }

    public static final O0 asPaddingValues(p1 p10, e e0) {
        return new G0(p10, e0);
    }

    public static final p1 exclude(p1 p10, p1 p11) {
        return new e0(p10, p11);
    }

    public static final p1 only-bOOhFvg(p1 p10, int v) {
        return new M0(p10, v, null);
    }

    public static final p1 union(p1 p10, p1 p11) {
        return new k1(p10, p11);
    }
}

