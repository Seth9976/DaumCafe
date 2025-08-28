package net.daum.android.cafe.v5.presentation.screen.composable.util;

import O.i;
import android.view.View;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.core.view.G0;
import androidx.core.view.W;
import g0.J;
import kotlin.collections.G;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;

public final class n implements a {
    public static final int $stable = 8;
    public final U7.a b;
    public final W c;
    public final int[] d;

    public n(View view0, U7.a a0) {
        A.checkNotNullParameter(view0, "view");
        A.checkNotNullParameter(a0, "canScroll");
        super();
        this.b = a0;
        W w0 = new W(view0);
        w0.setNestedScrollingEnabled(true);
        this.c = w0;
        this.d = new int[2];
        G0.setNestedScrollingEnabled(view0, true);
    }

    public n(View view0, U7.a a0, int v, s s0) {
        if((v & 2) != 0) {
            a0 = new e(10);
        }
        this(view0, a0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        W w0 = this.c;
        if(!w0.dispatchNestedFling(J.getX-impl(v1) * -1.0f, J.getY-impl(v1) * -1.0f, true)) {
            v1 = J.Companion.getZero-9UxMQ8M();
        }
        if(w0.hasNestedScrollingParent(0)) {
            w0.stopNestedScroll(0);
        }
        if(w0.hasNestedScrollingParent(1)) {
            w0.stopNestedScroll(1);
        }
        return J.box-impl(v1);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        int v3 = o.access$toViewType-GyEprt8(v2);
        if(this.c.startNestedScroll(o.access$getScrollAxes-k-4lQ0M(v1), v3)) {
            G.fill$default(this.d, 0, 0, 0, 6, null);
            int v4 = o.access$toViewType-GyEprt8(v2);
            this.c.dispatchNestedScroll(o.composeToViewOffset(i.getX-impl(v)), o.composeToViewOffset(i.getY-impl(v)), o.composeToViewOffset(i.getX-impl(v1)), o.composeToViewOffset(i.getY-impl(v1)), null, v4, this.d);
            return o.access$toOffset-Uv8p0NA(this.d, v1);
        }
        return i.Companion.getZero-F1C5BW0();
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        W w0 = this.c;
        if(!w0.dispatchNestedPreFling(J.getX-impl(v) * -1.0f, J.getY-impl(v) * -1.0f)) {
            v = J.Companion.getZero-9UxMQ8M();
        }
        if(w0.hasNestedScrollingParent(0)) {
            w0.stopNestedScroll(0);
        }
        if(w0.hasNestedScrollingParent(1)) {
            w0.stopNestedScroll(1);
        }
        return J.box-impl(v);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        if(!((Boolean)this.b.invoke()).booleanValue()) {
            return i.Companion.getZero-F1C5BW0();
        }
        int v2 = o.access$toViewType-GyEprt8(v1);
        if(this.c.startNestedScroll(o.access$getScrollAxes-k-4lQ0M(v), v2)) {
            G.fill$default(this.d, 0, 0, 0, 6, null);
            int v3 = o.access$toViewType-GyEprt8(v1);
            this.c.dispatchNestedPreScroll(o.composeToViewOffset(i.getX-impl(v)), o.composeToViewOffset(i.getY-impl(v)), this.d, null, v3);
            return o.access$toOffset-Uv8p0NA(this.d, v);
        }
        return i.Companion.getZero-F1C5BW0();
    }
}

