package androidx.compose.ui;

import U7.l;
import U7.p;

public interface w {
    public static final t Companion;

    static {
        w.Companion = t.b;
    }

    static w access$then$jd(w w0, w w1) {
        return w0.super.then(w1);
    }

    boolean all(l arg1);

    boolean any(l arg1);

    Object foldIn(Object arg1, p arg2);

    Object foldOut(Object arg1, p arg2);

    default w then(w w0) {
        return w0 == w.Companion ? this : new CombinedModifier(this, w0);
    }
}

