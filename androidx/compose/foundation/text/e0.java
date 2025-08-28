package androidx.compose.foundation.text;

import O.i;
import O.j;
import O.l;

public abstract class e0 {
    public static final long access$coerceIn-3MmeM6k(long v, l l0) {
        float f;
        if(i.getX-impl(v) < l0.getLeft()) {
            f = l0.getLeft();
        }
        else {
            f = i.getX-impl(v) > l0.getRight() ? l0.getRight() : i.getX-impl(v);
        }
        if(i.getY-impl(v) < l0.getTop()) {
            return j.Offset(f, l0.getTop());
        }
        return i.getY-impl(v) > l0.getBottom() ? j.Offset(f, l0.getBottom()) : j.Offset(f, i.getY-impl(v));
    }
}

