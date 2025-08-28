package androidx.glance;

import androidx.glance.layout.j;
import f1.a;
import kotlin.f;

public abstract class c {
    public static final y background(y y0, int v) {
        return c.background(y0, f1.c.ColorProvider(v));
    }

    public static final y background(y y0, a a0) {
        return y0.then(new d(a0));
    }

    public static final y background-4WTKRHQ(y y0, long v) {
        return c.background(y0, f1.c.ColorProvider-8_81llA(v));
    }

    public static final y background-PLcKuY0(y y0, B b0, int v, k k0) {
        return y0.then(new e(b0, v, k0, null));
    }

    public static y background-PLcKuY0$default(y y0, B b0, int v, k k0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = j.Companion.getFillBounds-Ae3V0ko();
        }
        if((v1 & 4) != 0) {
            k0 = null;
        }
        return c.background-PLcKuY0(y0, b0, v, k0);
    }

    @f
    public static final y background-l7F5y5Q(y y0, B b0, int v) {
        return y0.then(new e(b0, v, null, 4, null));
    }

    public static y background-l7F5y5Q$default(y y0, B b0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = j.Companion.getFillBounds-Ae3V0ko();
        }
        return c.background-l7F5y5Q(y0, b0, v);
    }
}

