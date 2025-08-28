package androidx.compose.foundation.text.handwriting;

import U7.a;
import U7.l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import g0.d;
import kotlin.L;

public final class StylusHandwritingNodeWithNegativePadding extends StylusHandwritingNode implements K {
    public static final int $stable;

    public StylusHandwritingNodeWithNegativePadding(a a0) {
        super(a0);
    }

    @Override  // androidx.compose.foundation.text.handwriting.StylusHandwritingNode
    public boolean interceptOutOfBoundsChildEvents() {
        return super.interceptOutOfBoundsChildEvents();
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        int v1 = q00.roundToPx-0680j_4(androidx.compose.foundation.text.handwriting.a.getHandwritingBoundsVerticalOffset());
        int v2 = q00.roundToPx-0680j_4(androidx.compose.foundation.text.handwriting.a.getHandwritingBoundsHorizontalOffset());
        N0 n00 = m00.measure-BRTryo0(d.offset-NN6Ew-U(v, v2 * 2, v1 * 2));
        return q0.layout$default(q00, n00.getWidth() - v2 * 2, n00.getHeight() - v1 * 2, null, new l(v2, v1) {
            final int $paddingHorizontalPx;
            final int $paddingVerticalPx;
            final N0 $placeable;

            {
                this.$placeable = n00;
                this.$paddingHorizontalPx = v;
                this.$paddingVerticalPx = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.place$default(m00, this.$placeable, -this.$paddingHorizontalPx, -this.$paddingVerticalPx, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.foundation.text.handwriting.StylusHandwritingNode
    public void onDensityChange() {
        super.onDensityChange();
    }

    @Override  // androidx.compose.foundation.text.handwriting.StylusHandwritingNode
    public void onViewConfigurationChange() {
        super.onViewConfigurationChange();
    }

    @Override  // androidx.compose.foundation.text.handwriting.StylusHandwritingNode
    public boolean sharePointerInputWithSiblings() {
        return true;
    }
}

