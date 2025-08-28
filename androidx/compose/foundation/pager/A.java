package androidx.compose.foundation.pager;

import O.i;
import Z7.B;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.nestedscroll.e;
import g0.J;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.d;

public final class a implements androidx.compose.ui.input.nestedscroll.a {
    public final PagerState b;
    public final Orientation c;

    public a(PagerState pagerState0, Orientation orientation0) {
        super();
        this.b = pagerState0;
        this.c = orientation0;
    }

    public final long consumeOnOrientation-QWom1Mo(long v, Orientation orientation0) {
        return orientation0 == Orientation.Vertical ? J.copy-OhffZ5M$default(v, 0.0f, 0.0f, 2, null) : J.copy-OhffZ5M$default(v, 0.0f, 0.0f, 1, null);
    }

    public final Orientation getOrientation() {
        return this.c;
    }

    public final PagerState getState() {
        return this.b;
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        return J.box-impl(this.consumeOnOrientation-QWom1Mo(v1, this.c));
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        if(e.equals-impl0(v2, e.Companion.getSideEffect-WNlRxjI()) && (this.c == Orientation.Horizontal ? i.getX-impl(v1) : i.getY-impl(v1)) != 0.0f) {
            throw new CancellationException("Scroll cancelled");
        }
        return i.Companion.getZero-F1C5BW0();
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        return androidx.compose.ui.input.nestedscroll.a.super.onPreFling-QWom1Mo(v, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        if(e.equals-impl0(v1, e.Companion.getUserInput-WNlRxjI())) {
            PagerState pagerState0 = this.b;
            if(((double)Math.abs(pagerState0.getCurrentPageOffsetFraction())) > 0.000001) {
                float f = pagerState0.getCurrentPageOffsetFraction() * ((float)pagerState0.getPageSize$foundation_release());
                int v2 = ((t)pagerState0.getLayoutInfo()).getPageSize();
                float f1 = ((float)(((t)pagerState0.getLayoutInfo()).getPageSpacing() + v2)) * -Math.signum(pagerState0.getCurrentPageOffsetFraction()) + f;
                if(pagerState0.getCurrentPageOffsetFraction() > 0.0f) {
                    float f2 = f1;
                    f1 = f;
                    f = f2;
                }
                float f3 = -pagerState0.dispatchRawDelta(-B.coerceIn((this.c == Orientation.Horizontal ? i.getX-impl(v) : i.getY-impl(v)), f, f1));
                float f4 = this.c == Orientation.Horizontal ? f3 : i.getX-impl(v);
                if(this.c != Orientation.Vertical) {
                    f3 = i.getY-impl(v);
                }
                return i.copy-dBAh8RU(v, f4, f3);
            }
        }
        return i.Companion.getZero-F1C5BW0();
    }
}

