package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.E;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.o;
import androidx.compose.runtime.s;
import g0.A;
import g0.e;

public abstract class i {
    public static final m SnapLayoutInfoProvider(LazyListState lazyListState0, p p0) {
        return new h(lazyListState0, p0);
    }

    public static m SnapLayoutInfoProvider$default(LazyListState lazyListState0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            p0 = n.INSTANCE;
        }
        return i.SnapLayoutInfoProvider(lazyListState0, p0);
    }

    public static final int calculateFinalSnappingItem(e e0, float f) {
        if(Math.abs(f) < e0.toPx-0680j_4(l.getMinFlingVelocityDp())) {
            return androidx.compose.foundation.gestures.snapping.e.Companion.getClosestItem-bbeMdSM();
        }
        return f > 0.0f ? androidx.compose.foundation.gestures.snapping.e.Companion.getNextItem-bbeMdSM() : androidx.compose.foundation.gestures.snapping.e.Companion.getPreviousItem-bbeMdSM();
    }

    public static final int getSingleAxisViewportSize(androidx.compose.foundation.lazy.n n0) {
        return ((o)n0).getOrientation() == Orientation.Vertical ? A.getHeight-impl(((o)n0).getViewportSize-YbymL2g()) : A.getWidth-impl(((o)n0).getViewportSize-YbymL2g());
    }

    public static final E rememberSnapFlingBehavior(LazyListState lazyListState0, p p0, androidx.compose.runtime.o o0, int v, int v1) {
        if((v1 & 2) != 0) {
            p0 = n.INSTANCE;
        }
        boolean z = (v & 14 ^ 6) > 4 && ((s)o0).changed(lazyListState0) || (v & 6) == 4;
        Object object0 = ((s)o0).rememberedValue();
        if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object0 = i.SnapLayoutInfoProvider(lazyListState0, p0);
            ((s)o0).updateRememberedValue(object0);
        }
        return l.rememberSnapFlingBehavior(((m)object0), ((s)o0), 0);
    }
}

