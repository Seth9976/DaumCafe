package androidx.compose.foundation.text.input;

import U7.p;
import f0.e;

public abstract class f {
    public static final d allCaps(d d0, e e0) {
        return f.then(d0, new a(e0));
    }

    public static final d byValue(d d0, p p0) {
        return f.then(d0, new androidx.compose.foundation.text.input.e(p0));
    }

    public static final d maxLength(d d0, int v) {
        return f.then(d0, new h(v));
    }

    public static final d then(d d0, d d1) {
        return new b(d0, d1);
    }
}

