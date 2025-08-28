package androidx.compose.foundation;

import O.i;
import O.j;
import android.widget.Magnifier;

public final class s0 extends q0 {
    public static final int $stable;

    public s0(Magnifier magnifier0) {
        super(magnifier0);
    }

    @Override  // androidx.compose.foundation.q0
    public void update-Wko1d7g(long v, long v1, float f) {
        if(!Float.isNaN(f)) {
            this.getMagnifier().setZoom(f);
        }
        if(j.isSpecified-k-4lQ0M(v1)) {
            this.getMagnifier().show(i.getX-impl(v), i.getY-impl(v), i.getX-impl(v1), i.getY-impl(v1));
            return;
        }
        this.getMagnifier().show(i.getX-impl(v), i.getY-impl(v));
    }
}

