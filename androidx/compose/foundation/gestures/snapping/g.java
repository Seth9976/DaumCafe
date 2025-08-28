package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.t;
import androidx.compose.foundation.lazy.grid.u;
import androidx.compose.foundation.lazy.grid.v;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import g0.A;

public abstract class g {
    public static final m SnapLayoutInfoProvider(LazyGridState lazyGridState0, p p0) {
        return new f(lazyGridState0, p0);
    }

    public static m SnapLayoutInfoProvider$default(LazyGridState lazyGridState0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            p0 = n.INSTANCE;
        }
        return g.SnapLayoutInfoProvider(lazyGridState0, p0);
    }

    public static final int getSingleAxisViewportSize(t t0) {
        return ((u)t0).getOrientation() == Orientation.Vertical ? A.getHeight-impl(((u)t0).getViewportSize-YbymL2g()) : A.getWidth-impl(((u)t0).getViewportSize-YbymL2g());
    }

    public static final int offsetOnMainAxis(androidx.compose.foundation.lazy.grid.m m0, Orientation orientation0) {
        return orientation0 == Orientation.Vertical ? g0.u.getY-impl(((v)m0).getOffset-nOcc-ac()) : g0.u.getX-impl(((v)m0).getOffset-nOcc-ac());
    }

    public static final E rememberSnapFlingBehavior(LazyGridState lazyGridState0, p p0, o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            p0 = n.INSTANCE;
        }
        boolean z = (v & 14 ^ 6) > 4 && ((s)o0).changed(lazyGridState0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == o.Companion.getEmpty()) {
            object0 = g.SnapLayoutInfoProvider(lazyGridState0, p0);
            ((s)o0).updateRememberedValue(object0);
        }
        return l.rememberSnapFlingBehavior(((m)object0), ((s)o0), 0);
    }

    public static final int sizeOnMainAxis(androidx.compose.foundation.lazy.grid.m m0, Orientation orientation0) {
        return orientation0 == Orientation.Vertical ? A.getHeight-impl(((v)m0).getSize-YbymL2g()) : A.getWidth-impl(((v)m0).getSize-YbymL2g());
    }
}

