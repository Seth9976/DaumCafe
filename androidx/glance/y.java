package androidx.glance;

import U7.l;
import U7.p;

public interface y {
    public static final w Companion;

    static {
        y.Companion = w.a;
    }

    static y access$then$jd(y y0, y y1) {
        return y0.super.then(y1);
    }

    boolean all(l arg1);

    boolean any(l arg1);

    Object foldIn(Object arg1, p arg2);

    Object foldOut(Object arg1, p arg2);

    default y then(y y0) {
        return y0 == y.Companion ? this : new CombinedGlanceModifier(this, y0);
    }
}

