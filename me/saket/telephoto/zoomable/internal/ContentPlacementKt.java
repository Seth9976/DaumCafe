package me.saket.telephoto.zoomable.internal;

import O.i;
import O.l;
import O.r;
import U7.a;
import Z7.B;
import androidx.compose.ui.g;
import androidx.compose.ui.unit.LayoutDirection;
import g0.u;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.n;

public abstract class ContentPlacementKt {
    public static final long calculateTopLeftToOverlapWith-x_KDEd0(l l0, long v, g g0, LayoutDirection layoutDirection0) {
        A.checkNotNullParameter(l0, "$this$calculateTopLeftToOverlapWith");
        A.checkNotNullParameter(g0, "alignment");
        A.checkNotNullParameter(layoutDirection0, "layoutDirection");
        if(v == r.Companion.getUnspecified-NH-jbRc()) {
            throw new IllegalStateException("Whoops Modifier.zoomable() is not supposed to handle gestures yet. Please file an issue on https://github.com/saket/telephoto/issues?");
        }
        me.saket.telephoto.zoomable.internal.ContentPlacementKt.calculateTopLeftToOverlapWith.alignedOffset.2 contentPlacementKt$calculateTopLeftToOverlapWith$alignedOffset$20 = new a(g0, l0, v, layoutDirection0) {
            final g $alignment;
            final long $destination;
            final LayoutDirection $layoutDirection;
            final l $this_calculateTopLeftToOverlapWith;

            {
                this.$alignment = g0;
                this.$this_calculateTopLeftToOverlapWith = l0;
                this.$destination = v;
                this.$layoutDirection = layoutDirection0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return u.box-impl(this.invoke-nOcc-ac());
            }

            public final long invoke-nOcc-ac() {
                long v = c.roundToIntSize-uvyYCjk(this.$this_calculateTopLeftToOverlapWith.getSize-NH-jbRc());
                long v1 = c.roundToIntSize-uvyYCjk(this.$destination);
                return this.$alignment.align-KFBX0sM(v, v1, this.$layoutDirection);
            }
        };
        kotlin.l l1 = n.lazy(LazyThreadSafetyMode.NONE, contentPlacementKt$calculateTopLeftToOverlapWith$alignedOffset$20);
        long v1 = l0.getTopLeft-F1C5BW0();
        float f = Float.compare(l0.getWidth(), r.getWidth-impl(v)) < 0 ? ((float)u.getX-impl(((u)l1.getValue()).unbox-impl())) : B.coerceIn(i.getX-impl(l0.getTopLeft-F1C5BW0()), B.coerceAtMost(r.getWidth-impl(v) - l0.getWidth(), 0.0f), 0.0f);
        return l0.getHeight() >= r.getHeight-impl(v) ? i.copy-dBAh8RU(v1, f, B.coerceIn(i.getY-impl(l0.getTopLeft-F1C5BW0()), B.coerceAtMost(r.getHeight-impl(v) - l0.getHeight(), 0.0f), 0.0f)) : i.copy-dBAh8RU(v1, f, ((float)u.getY-impl(((u)l1.getValue()).unbox-impl())));
    }
}

