package androidx.compose.ui.layout;

import g0.c;

public final class s0 implements m0 {
    public final J b;
    public final MeasuringIntrinsics.IntrinsicMinMax c;
    public final MeasuringIntrinsics.IntrinsicWidthHeight d;

    public s0(J j0, MeasuringIntrinsics.IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax0, MeasuringIntrinsics.IntrinsicWidthHeight measuringIntrinsics$IntrinsicWidthHeight0) {
        super();
        this.b = j0;
        this.c = measuringIntrinsics$IntrinsicMinMax0;
        this.d = measuringIntrinsics$IntrinsicWidthHeight0;
    }

    public final J getMeasurable() {
        return this.b;
    }

    public final MeasuringIntrinsics.IntrinsicMinMax getMinMax() {
        return this.c;
    }

    @Override  // androidx.compose.ui.layout.m0
    public Object getParentData() {
        return this.b.getParentData();
    }

    public final MeasuringIntrinsics.IntrinsicWidthHeight getWidthHeight() {
        return this.d;
    }

    @Override  // androidx.compose.ui.layout.m0
    public int maxIntrinsicHeight(int v) {
        return this.b.maxIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0
    public int maxIntrinsicWidth(int v) {
        return this.b.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.layout.m0
    public N0 measure-BRTryo0(long v) {
        int v1 = 0x7FFF;
        MeasuringIntrinsics.IntrinsicMinMax measuringIntrinsics$IntrinsicMinMax0 = this.c;
        J j0 = this.b;
        if(this.d == MeasuringIntrinsics.IntrinsicWidthHeight.Width) {
            int v2 = measuringIntrinsics$IntrinsicMinMax0 == MeasuringIntrinsics.IntrinsicMinMax.Max ? j0.maxIntrinsicWidth(c.getMaxHeight-impl(v)) : j0.minIntrinsicWidth(c.getMaxHeight-impl(v));
            if(c.getHasBoundedHeight-impl(v)) {
                v1 = c.getMaxHeight-impl(v);
            }
            return new t0(v2, v1);
        }
        int v3 = measuringIntrinsics$IntrinsicMinMax0 == MeasuringIntrinsics.IntrinsicMinMax.Max ? j0.maxIntrinsicHeight(c.getMaxWidth-impl(v)) : j0.minIntrinsicHeight(c.getMaxWidth-impl(v));
        if(c.getHasBoundedWidth-impl(v)) {
            v1 = c.getMaxWidth-impl(v);
        }
        return new t0(v1, v3);
    }

    @Override  // androidx.compose.ui.layout.m0
    public int minIntrinsicHeight(int v) {
        return this.b.minIntrinsicHeight(v);
    }

    @Override  // androidx.compose.ui.layout.m0
    public int minIntrinsicWidth(int v) {
        return this.b.minIntrinsicWidth(v);
    }
}

