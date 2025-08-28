package androidx.compose.ui.text.font;

import kotlin.f;

public abstract class y {
    public static final q Font-F3nL8kk(int v, T t0, int v1, int v2, P p0) {
        return new h0(v, t0, v1, p0, v2, null);
    }

    public static q Font-F3nL8kk$default(int v, T t0, int v1, int v2, P p0, int v3, Object object0) {
        if((v3 & 2) != 0) {
            t0 = T.Companion.getNormal();
        }
        if((v3 & 4) != 0) {
            v1 = H.Companion.getNormal-_-LCdwA();
        }
        if((v3 & 8) != 0) {
            v2 = E.Companion.getBlocking-PKNRLFQ();
        }
        if((v3 & 16) != 0) {
            p0 = Q.INSTANCE.Settings-6EWAqTQ(t0, v1, new L[0]);
        }
        return y.Font-F3nL8kk(v, t0, v1, v2, p0);
    }

    @f
    public static final q Font-RetOiIg(int v, T t0, int v1) {
        return new h0(v, t0, v1, null, E.Companion.getBlocking-PKNRLFQ(), 8, null);
    }

    public static q Font-RetOiIg$default(int v, T t0, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            t0 = T.Companion.getNormal();
        }
        if((v2 & 4) != 0) {
            v1 = H.Companion.getNormal-_-LCdwA();
        }
        return y.Font-RetOiIg(v, t0, v1);
    }

    public static final q Font-YpTlLL0(int v, T t0, int v1, int v2) {
        return new h0(v, t0, v1, new P(new L[0]), v2, null);
    }

    public static q Font-YpTlLL0$default(int v, T t0, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            t0 = T.Companion.getNormal();
        }
        if((v3 & 4) != 0) {
            v1 = H.Companion.getNormal-_-LCdwA();
        }
        if((v3 & 8) != 0) {
            v2 = E.Companion.getBlocking-PKNRLFQ();
        }
        return y.Font-YpTlLL0(v, t0, v1, v2);
    }

    public static final t toFontFamily(q q0) {
        return u.FontFamily(new q[]{q0});
    }
}

