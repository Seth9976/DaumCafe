package androidx.compose.ui.graphics;

import kotlin.jvm.internal.s;

public final class c0 {
    public c0(s s0) {
        super();
    }

    public final d0 colorMatrix-jHG-Opc(float[] arr_f) {
        return new g0(arr_f, null);
    }

    public final d0 lighting--OWjLjI(long v, long v1) {
        return new F0(v, v1, null);
    }

    public final d0 tint-xETnrds(long v, int v1) {
        return new L(v, v1, null);
    }

    public static d0 tint-xETnrds$default(c0 c00, long v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v1 = K.Companion.getSrcIn-0nO6VwU();
        }
        return c00.tint-xETnrds(v, v1);
    }
}

