package androidx.compose.foundation.gestures.snapping;

import O.i;
import U7.q;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.pager.A;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.t;
import androidx.compose.ui.unit.LayoutDirection;

public abstract class k {
    public static final m SnapLayoutInfoProvider(PagerState pagerState0, A a0, q q0) {
        return new j(pagerState0, a0, q0);
    }

    public static final float a(PagerState pagerState0) {
        return ((t)pagerState0.getLayoutInfo()).getOrientation() == Orientation.Horizontal ? i.getX-impl(pagerState0.getUpDownDifference-F1C5BW0$foundation_release()) : i.getY-impl(pagerState0.getUpDownDifference-F1C5BW0$foundation_release());
    }

    public static final float access$dragGestureDelta(PagerState pagerState0) {
        return k.a(pagerState0);
    }

    public static final boolean access$isScrollingForward(PagerState pagerState0) {
        return k.b(pagerState0);
    }

    public static final boolean b(PagerState pagerState0) {
        boolean z = ((t)pagerState0.getLayoutInfo()).getReverseLayout();
        return k.a(pagerState0) > 0.0f && z || k.a(pagerState0) <= 0.0f && !z;
    }

    public static final float calculateFinalSnappingBound(PagerState pagerState0, LayoutDirection layoutDirection0, float f, float f1, float f2, float f3) {
        boolean z;
        if(((t)pagerState0.getLayoutInfo()).getOrientation() == Orientation.Vertical) {
            z = k.b(pagerState0);
        }
        else {
            z = layoutDirection0 == LayoutDirection.Ltr ? k.b(pagerState0) : !k.b(pagerState0);
        }
        int v = ((t)pagerState0.getLayoutInfo()).getPageSize();
        float f4 = v == 0 ? 0.0f : k.a(pagerState0) / ((float)v);
        int v1 = androidx.compose.foundation.gestures.snapping.i.calculateFinalSnappingItem(pagerState0.getDensity$foundation_release(), f1);
        d d0 = e.Companion;
        if(e.equals-impl0(v1, d0.getClosestItem-bbeMdSM())) {
            if(Math.abs(f4 - ((float)(((int)f4)))) > f) {
                return z ? f3 : f2;
            }
            if(Math.abs(f4) >= Math.abs(pagerState0.getPositionThresholdFraction$foundation_release())) {
                return z ? f2 : f3;
            }
            return Math.abs(f2) < Math.abs(f3) ? f2 : f3;
        }
        if(e.equals-impl0(v1, d0.getNextItem-bbeMdSM())) {
            return f3;
        }
        return e.equals-impl0(v1, d0.getPreviousItem-bbeMdSM()) ? f2 : 0.0f;
    }
}

