package dev.chrisbanes.haze;

import O.i;
import O.r;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class c {
    public static final int $stable;
    public final D0 a;
    public final D0 b;
    public final D0 c;
    public final D0 d;

    public c(long v, long v1, w1 w10, j j0, int v2, s s0) {
        this(((v2 & 1) == 0 ? v : r.Companion.getUnspecified-NH-jbRc()), ((v2 & 2) == 0 ? v1 : i.Companion.getUnspecified-F1C5BW0()), ((v2 & 4) == 0 ? w10 : m1.getRectangleShape()), ((v2 & 8) == 0 ? j0 : j.Companion.getUnspecified()), null);
    }

    public c(long v, long v1, w1 w10, j j0, s s0) {
        A.checkNotNullParameter(w10, "shape");
        A.checkNotNullParameter(j0, "style");
        super();
        this.a = S1.mutableStateOf$default(r.box-impl(v), null, 2, null);
        this.b = S1.mutableStateOf$default(i.box-impl(v1), null, 2, null);
        this.c = S1.mutableStateOf$default(w10, null, 2, null);
        this.d = S1.mutableStateOf$default(j0, null, 2, null);
    }

    public final long getPositionOnScreen-F1C5BW0() {
        return ((i)this.b.getValue()).unbox-impl();
    }

    public final w1 getShape() {
        return (w1)this.c.getValue();
    }

    public final long getSize-NH-jbRc() {
        return ((r)this.a.getValue()).unbox-impl();
    }

    public final j getStyle() {
        return (j)this.d.getValue();
    }

    // 去混淆评级： 低(20)
    public final boolean isValid() {
        return this.getSize-NH-jbRc() != r.Companion.getUnspecified-NH-jbRc() && O.j.isSpecified-k-4lQ0M(this.getPositionOnScreen-F1C5BW0()) && !r.isEmpty-impl(this.getSize-NH-jbRc());
    }

    public final void reset$haze_release() {
        this.setPositionOnScreen-k-4lQ0M$haze_release(i.Companion.getUnspecified-F1C5BW0());
        this.setSize-uvyYCjk$haze_release(r.Companion.getUnspecified-NH-jbRc());
    }

    public final void setPositionOnScreen-k-4lQ0M$haze_release(long v) {
        i i0 = i.box-impl(v);
        this.b.setValue(i0);
    }

    public final void setShape$haze_release(w1 w10) {
        A.checkNotNullParameter(w10, "<set-?>");
        this.c.setValue(w10);
    }

    public final void setSize-uvyYCjk$haze_release(long v) {
        r r0 = r.box-impl(v);
        this.a.setValue(r0);
    }

    public final void setStyle$haze_release(j j0) {
        A.checkNotNullParameter(j0, "<set-?>");
        this.d.setValue(j0);
    }
}

