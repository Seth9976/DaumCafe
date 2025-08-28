package androidx.compose.material3;

import O.i;
import O.j;
import U7.l;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.material3.internal.E;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.compose.ui.input.nestedscroll.e;
import g0.J;
import kotlin.coroutines.d;

public final class g2 implements a {
    public final SheetState b;
    public final l c;
    public final Orientation d;

    public g2(SheetState sheetState0, Orientation orientation0, l l0) {
        super();
        this.b = sheetState0;
        this.c = l0;
        this.d = orientation0;
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        this.c.invoke(O7.a.boxFloat((this.d == Orientation.Horizontal ? J.getX-impl(v1) : J.getY-impl(v1))));
        return J.box-impl(v1);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        if(e.equals-impl0(v2, e.Companion.getUserInput-WNlRxjI())) {
            float f = this.b.getAnchoredDraggableState$material3_release().dispatchRawDelta((this.d == Orientation.Horizontal ? i.getX-impl(v1) : i.getY-impl(v1)));
            float f1 = this.d == Orientation.Horizontal ? f : 0.0f;
            if(this.d != Orientation.Vertical) {
                f = 0.0f;
            }
            return j.Offset(f1, f);
        }
        return i.Companion.getZero-F1C5BW0();
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        float f = this.d == Orientation.Horizontal ? J.getX-impl(v) : J.getY-impl(v);
        if(f < 0.0f && this.b.requireOffset() > ((E)this.b.getAnchoredDraggableState$material3_release().getAnchors()).minAnchor()) {
            this.c.invoke(O7.a.boxFloat(f));
            return J.box-impl(v);
        }
        return J.box-impl(J.Companion.getZero-9UxMQ8M());
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        Orientation orientation0 = Orientation.Horizontal;
        Orientation orientation1 = this.d;
        float f = orientation1 == orientation0 ? i.getX-impl(v) : i.getY-impl(v);
        float f1 = 0.0f;
        if(f < 0.0f && e.equals-impl0(v1, e.Companion.getUserInput-WNlRxjI())) {
            float f2 = this.b.getAnchoredDraggableState$material3_release().dispatchRawDelta(f);
            if(orientation1 == Orientation.Vertical) {
                f1 = f2;
            }
            return j.Offset((orientation1 == orientation0 ? f2 : 0.0f), f1);
        }
        return i.Companion.getZero-F1C5BW0();
    }
}

