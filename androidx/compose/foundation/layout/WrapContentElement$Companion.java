package androidx.compose.foundation.layout;

import U7.p;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.g;
import androidx.compose.ui.k;
import androidx.compose.ui.unit.LayoutDirection;
import g0.A;
import g0.u;
import g0.v;
import kotlin.jvm.internal.s;

public final class WrapContentElement.Companion {
    public WrapContentElement.Companion(s s0) {
        super();
    }

    public final WrapContentElement height(f f0, boolean z) {
        androidx.compose.foundation.layout.WrapContentElement.Companion.height.1 wrapContentElement$Companion$height$10 = new p() {
            final f $align;

            {
                this.$align = f0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return u.box-impl(this.invoke-5SAbXVA(((A)object0).unbox-impl(), ((LayoutDirection)object1)));
            }

            public final long invoke-5SAbXVA(long v, LayoutDirection layoutDirection0) {
                return v.IntOffset(0, ((k)this.$align).align(0, A.getHeight-impl(v)));
            }
        };
        return new WrapContentElement(Direction.Vertical, z, wrapContentElement$Companion$height$10, f0, "wrapContentHeight");
    }

    public final WrapContentElement size(g g0, boolean z) {
        androidx.compose.foundation.layout.WrapContentElement.Companion.size.1 wrapContentElement$Companion$size$10 = new p() {
            final g $align;

            {
                this.$align = g0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return u.box-impl(this.invoke-5SAbXVA(((A)object0).unbox-impl(), ((LayoutDirection)object1)));
            }

            public final long invoke-5SAbXVA(long v, LayoutDirection layoutDirection0) {
                long v1 = A.Companion.getZero-YbymL2g();
                return this.$align.align-KFBX0sM(v1, v, layoutDirection0);
            }
        };
        return new WrapContentElement(Direction.Both, z, wrapContentElement$Companion$size$10, g0, "wrapContentSize");
    }

    public final WrapContentElement width(e e0, boolean z) {
        androidx.compose.foundation.layout.WrapContentElement.Companion.width.1 wrapContentElement$Companion$width$10 = new p() {
            final e $align;

            {
                this.$align = e0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return u.box-impl(this.invoke-5SAbXVA(((A)object0).unbox-impl(), ((LayoutDirection)object1)));
            }

            public final long invoke-5SAbXVA(long v, LayoutDirection layoutDirection0) {
                return v.IntOffset(this.$align.align(0, A.getWidth-impl(v), layoutDirection0), 0);
            }
        };
        return new WrapContentElement(Direction.Horizontal, z, wrapContentElement$Companion$width$10, e0, "wrapContentWidth");
    }
}

