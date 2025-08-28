package androidx.compose.foundation.layout;

import B.e;
import U7.l;
import U7.p;
import androidx.collection.s;
import androidx.compose.animation.j0;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import g0.c;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class FlowLayoutOverflowState {
    public static final int $stable = 8;
    public final FlowLayoutOverflow.OverflowType a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public m0 f;
    public N0 g;
    public m0 h;
    public N0 i;
    public s j;
    public s k;
    public p l;

    public FlowLayoutOverflowState(FlowLayoutOverflow.OverflowType flowLayoutOverflow$OverflowType0, int v, int v1) {
        super();
        this.a = flowLayoutOverflow$OverflowType0;
        this.b = v;
        this.c = v1;
        this.d = -1;
    }

    public final FlowLayoutOverflow.OverflowType component1$foundation_layout_release() {
        return this.a;
    }

    public final int component2$foundation_layout_release() {
        return this.b;
    }

    public final int component3$foundation_layout_release() {
        return this.c;
    }

    public final FlowLayoutOverflowState copy(FlowLayoutOverflow.OverflowType flowLayoutOverflow$OverflowType0, int v, int v1) {
        return new FlowLayoutOverflowState(flowLayoutOverflow$OverflowType0, v, v1);
    }

    public static FlowLayoutOverflowState copy$default(FlowLayoutOverflowState flowLayoutOverflowState0, FlowLayoutOverflow.OverflowType flowLayoutOverflow$OverflowType0, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            flowLayoutOverflow$OverflowType0 = flowLayoutOverflowState0.a;
        }
        if((v2 & 2) != 0) {
            v = flowLayoutOverflowState0.b;
        }
        if((v2 & 4) != 0) {
            v1 = flowLayoutOverflowState0.c;
        }
        return flowLayoutOverflowState0.copy(flowLayoutOverflow$OverflowType0, v, v1);
    }

    public final o0 ellipsisInfo$foundation_layout_release(boolean z, int v, int v1) {
        N0 n00;
        m0 m01;
        s s0;
        m0 m00;
        switch(w0.$EnumSwitchMapping$0[this.a.ordinal()]) {
            case 1: 
            case 2: {
                return null;
            }
            case 3: 
            case 4: {
                if(z) {
                    p p0 = this.l;
                    if(p0 == null) {
                        m00 = this.f;
                    }
                    else {
                        Integer integer0 = this.getNoOfItemsShown$foundation_layout_release();
                        m00 = (m0)p0.invoke(Boolean.TRUE, integer0);
                        if(m00 == null) {
                            m00 = this.f;
                        }
                    }
                    s0 = this.j;
                    if(this.l == null) {
                        m01 = m00;
                        n00 = this.g;
                    }
                    else {
                        m01 = m00;
                        n00 = null;
                    }
                }
                else {
                    if(v < this.b - 1 || v1 < this.c) {
                        m00 = null;
                    }
                    else {
                        p p1 = this.l;
                        if(p1 == null) {
                            m00 = this.h;
                        }
                        else {
                            Integer integer1 = this.getNoOfItemsShown$foundation_layout_release();
                            m00 = (m0)p1.invoke(Boolean.FALSE, integer1);
                            if(m00 == null) {
                                m00 = this.h;
                            }
                        }
                    }
                    s0 = this.k;
                    if(this.l == null) {
                        m01 = m00;
                        n00 = this.i;
                    }
                    else {
                        m01 = m00;
                        n00 = null;
                    }
                }
                if(m01 == null) {
                    return null;
                }
                A.checkNotNull(s0);
                return new o0(m01, n00, s0.unbox-impl(), false, 8, null);
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final s ellipsisSize-F35zm-w$foundation_layout_release(boolean z, int v, int v1) {
        switch(w0.$EnumSwitchMapping$0[this.a.ordinal()]) {
            case 1: 
            case 2: {
                return null;
            }
            case 3: {
                return z ? this.j : null;
            }
            case 4: {
                if(z) {
                    return this.j;
                }
                return v + 1 < this.b || v1 < this.c ? null : this.k;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FlowLayoutOverflowState)) {
            return false;
        }
        if(this.a != ((FlowLayoutOverflowState)object0).a) {
            return false;
        }
        return this.b == ((FlowLayoutOverflowState)object0).b ? this.c == ((FlowLayoutOverflowState)object0).c : false;
    }

    public final int getItemCount$foundation_layout_release() {
        return this.e;
    }

    public final int getItemShown$foundation_layout_release() {
        return this.d;
    }

    public final int getMinCrossAxisSizeToShowCollapse$foundation_layout_release() {
        return this.c;
    }

    public final int getMinLinesToShowCollapse$foundation_layout_release() {
        return this.b;
    }

    public final int getNoOfItemsShown$foundation_layout_release() {
        int v = this.d;
        if(v == -1) {
            throw new IllegalStateException("Accessing noOfItemsShown before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.");
        }
        return v;
    }

    public final FlowLayoutOverflow.OverflowType getType$foundation_layout_release() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.c + j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F);
    }

    public final void setItemCount$foundation_layout_release(int v) {
        this.e = v;
    }

    public final void setItemShown$foundation_layout_release(int v) {
        this.d = v;
    }

    public final void setOverflowMeasurables--hBUhpc$foundation_layout_release(FlowLineMeasurePolicy flowLineMeasurePolicy0, m0 m00, m0 m01, long v) {
        LayoutOrientation layoutOrientation0 = flowLineMeasurePolicy0.isHorizontal() ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical;
        long v1 = androidx.compose.foundation.layout.N0.toBoxConstraints-OenEA2s(androidx.compose.foundation.layout.N0.copy-yUG9Ft0$default(androidx.compose.foundation.layout.N0.constructor-impl(v, layoutOrientation0), 0, 0, 0, 0, 10, null), layoutOrientation0);
        if(m00 != null) {
            FlowLayoutKt.measureAndCache-rqJ1uqs(m00, flowLineMeasurePolicy0, v1, new l(flowLineMeasurePolicy0) {
                final FlowLineMeasurePolicy $measurePolicy;

                {
                    FlowLayoutOverflowState.this = flowLayoutOverflowState0;
                    this.$measurePolicy = flowLineMeasurePolicy0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((N0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(N0 n00) {
                    int v1;
                    int v;
                    if(n00 == null) {
                        v = 0;
                        v1 = 0;
                    }
                    else {
                        v = this.$measurePolicy.mainAxisSize(n00);
                        v1 = this.$measurePolicy.crossAxisSize(n00);
                    }
                    s s0 = s.box-impl(s.constructor-impl(v, v1));
                    FlowLayoutOverflowState.this.j = s0;
                    FlowLayoutOverflowState.this.g = n00;
                }
            });
            this.f = m00;
        }
        if(m01 != null) {
            FlowLayoutKt.measureAndCache-rqJ1uqs(m01, flowLineMeasurePolicy0, v1, new l(flowLineMeasurePolicy0) {
                final FlowLineMeasurePolicy $measurePolicy;

                {
                    FlowLayoutOverflowState.this = flowLayoutOverflowState0;
                    this.$measurePolicy = flowLineMeasurePolicy0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((N0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(N0 n00) {
                    int v1;
                    int v;
                    if(n00 == null) {
                        v = 0;
                        v1 = 0;
                    }
                    else {
                        v = this.$measurePolicy.mainAxisSize(n00);
                        v1 = this.$measurePolicy.crossAxisSize(n00);
                    }
                    s s0 = s.box-impl(s.constructor-impl(v, v1));
                    FlowLayoutOverflowState.this.k = s0;
                    FlowLayoutOverflowState.this.i = n00;
                }
            });
            this.h = m01;
        }
    }

    public final void setOverflowMeasurables--hBUhpc$foundation_layout_release(J j0, J j1, boolean z, long v) {
        long v1 = androidx.compose.foundation.layout.N0.constructor-impl(v, (z ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical));
        if(j0 != null) {
            int v2 = FlowLayoutKt.mainAxisMin(j0, z, c.getMaxHeight-impl(v1));
            this.j = s.box-impl(s.constructor-impl(v2, FlowLayoutKt.crossAxisMin(j0, z, v2)));
            this.f = j0 instanceof m0 ? ((m0)j0) : null;
            this.g = null;
        }
        if(j1 != null) {
            int v3 = FlowLayoutKt.mainAxisMin(j1, z, c.getMaxHeight-impl(v1));
            this.k = s.box-impl(s.constructor-impl(v3, FlowLayoutKt.crossAxisMin(j1, z, v3)));
            this.h = j1 instanceof m0 ? ((m0)j1) : null;
            this.i = null;
        }
    }

    public final void setOverflowMeasurables-VKLhPVY$foundation_layout_release(FlowLineMeasurePolicy flowLineMeasurePolicy0, long v, p p0) {
        this.d = 0;
        this.l = p0;
        this.setOverflowMeasurables--hBUhpc$foundation_layout_release(flowLineMeasurePolicy0, ((m0)p0.invoke(Boolean.TRUE, 0)), ((m0)p0.invoke(Boolean.FALSE, 0)), v);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("FlowLayoutOverflowState(type=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", minLinesToShowCollapse=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", minCrossAxisSizeToShowCollapse=");
        return e.r(stringBuilder0, this.c, ')');
    }
}

