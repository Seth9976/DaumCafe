package androidx.compose.foundation;

import U7.l;
import Z7.B;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.c;
import kotlin.L;

public final class ScrollingLayoutNode extends v implements K {
    public static final int $stable = 8;
    public ScrollState o;
    public boolean p;
    public boolean q;

    public ScrollingLayoutNode(ScrollState scrollState0, boolean z, boolean z1) {
        super();
        this.o = scrollState0;
        this.p = z;
        this.q = z1;
    }

    public final ScrollState getScrollerState() {
        return this.o;
    }

    public final boolean isReversed() {
        return this.p;
    }

    public final boolean isVertical() {
        return this.q;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.q ? j0.maxIntrinsicHeight(v) : j0.maxIntrinsicHeight(0x7FFFFFFF);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.q ? j0.maxIntrinsicWidth(0x7FFFFFFF) : j0.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        t.checkScrollableContainerConstraints-K40F9xA(v, (this.q ? Orientation.Vertical : Orientation.Horizontal));
        int v1 = 0x7FFFFFFF;
        int v2 = this.q ? 0x7FFFFFFF : c.getMaxHeight-impl(v);
        if(this.q) {
            v1 = c.getMaxWidth-impl(v);
        }
        N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, v1, 0, v2, 5, null));
        int v3 = B.coerceAtMost(n00.getWidth(), c.getMaxWidth-impl(v));
        int v4 = B.coerceAtMost(n00.getHeight(), c.getMaxHeight-impl(v));
        int v5 = n00.getHeight() - v4;
        int v6 = n00.getWidth();
        if(!this.q) {
            v5 = v6 - v3;
        }
        this.o.setMaxValue$foundation_release(v5);
        this.o.setViewportSize$foundation_release((this.q ? v4 : v3));
        return q0.layout$default(q00, v3, v4, null, new l(v5, n00) {
            final N0 $placeable;
            final int $side;

            {
                ScrollingLayoutNode.this = scrollingLayoutNode0;
                this.$side = v;
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                int v = 0;
                int v1 = B.coerceIn(ScrollingLayoutNode.this.getScrollerState().getValue(), 0, this.$side);
                int v2 = ScrollingLayoutNode.this.isReversed() ? v1 - this.$side : -v1;
                int v3 = ScrollingLayoutNode.this.isVertical() ? 0 : v2;
                if(ScrollingLayoutNode.this.isVertical()) {
                    v = v2;
                }
                m00.withMotionFrameOfReferencePlacement(new l(v3, v) {
                    final N0 $placeable;
                    final int $xOffset;
                    final int $yOffset;

                    {
                        this.$placeable = n00;
                        this.$xOffset = v;
                        this.$yOffset = v1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((M0)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(M0 m00) {
                        M0.placeRelativeWithLayer$default(m00, this.$placeable, this.$xOffset, this.$yOffset, 0.0f, null, 12, null);
                    }
                });
            }
        }, 4, null);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.q ? j0.minIntrinsicHeight(v) : j0.minIntrinsicHeight(0x7FFFFFFF);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.q ? j0.minIntrinsicWidth(0x7FFFFFFF) : j0.minIntrinsicWidth(v);
    }

    public final void setReversed(boolean z) {
        this.p = z;
    }

    public final void setScrollerState(ScrollState scrollState0) {
        this.o = scrollState0;
    }

    public final void setVertical(boolean z) {
        this.q = z;
    }
}

