package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import O.i;
import U7.l;
import androidx.compose.ui.input.nestedscroll.a;
import kotlin.coroutines.d;

public final class p implements a {
    public final l b;

    public p(l l0) {
        super();
        this.b = l0;
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPostFling-RZ2iAVY(long v, long v1, d d0) {
        return a.super.onPostFling-RZ2iAVY(v, v1, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPostScroll-DzOQY0M(long v, long v1, int v2) {
        return a.super.onPostScroll-DzOQY0M(v, v1, v2);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public Object onPreFling-QWom1Mo(long v, d d0) {
        return a.super.onPreFling-QWom1Mo(v, d0);
    }

    @Override  // androidx.compose.ui.input.nestedscroll.a
    public long onPreScroll-OzD1aCk(long v, int v1) {
        float f = i.getY-impl(v);
        l l0 = this.b;
        if(Float.compare(f, -10.0f) < 0) {
            l0.invoke(Boolean.FALSE);
            return i.Companion.getZero-F1C5BW0();
        }
        if(f > 10.0f) {
            l0.invoke(Boolean.TRUE);
        }
        return i.Companion.getZero-F1C5BW0();
    }
}

