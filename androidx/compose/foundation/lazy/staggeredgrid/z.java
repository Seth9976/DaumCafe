package androidx.compose.foundation.lazy.staggeredgrid;

import U7.l;
import androidx.compose.foundation.lazy.layout.g;
import androidx.compose.foundation.lazy.layout.h;
import androidx.compose.foundation.lazy.layout.i0;

public final class z {
    public static final int $stable = 8;
    public final h a;

    public z(h h0) {
        super();
        this.a = h0;
    }

    public final h getIntervals() {
        return this.a;
    }

    public final boolean isFullSpan(int v) {
        if(v >= 0) {
            h h0 = this.a;
            if(v < ((i0)h0).getSize()) {
                g g0 = ((i0)h0).get(v);
                l l0 = ((e)g0.getValue()).getSpan();
                return l0 != null && l0.invoke(((int)(v - g0.getStartIndex()))) == F.Companion.getFullLine();
            }
        }
        return false;
    }
}

