package androidx.compose.ui.node;

import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import g0.c;

public final class J0 implements m0 {
    public final J b;
    public final NodeMeasuringIntrinsics.IntrinsicMinMax c;
    public final NodeMeasuringIntrinsics.IntrinsicWidthHeight d;

    public J0(J j0, NodeMeasuringIntrinsics.IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax0, NodeMeasuringIntrinsics.IntrinsicWidthHeight nodeMeasuringIntrinsics$IntrinsicWidthHeight0) {
        super();
        this.b = j0;
        this.c = nodeMeasuringIntrinsics$IntrinsicMinMax0;
        this.d = nodeMeasuringIntrinsics$IntrinsicWidthHeight0;
    }

    public final J getMeasurable() {
        return this.b;
    }

    public final NodeMeasuringIntrinsics.IntrinsicMinMax getMinMax() {
        return this.c;
    }

    @Override  // androidx.compose.ui.layout.m0
    public Object getParentData() {
        return this.b.getParentData();
    }

    public final NodeMeasuringIntrinsics.IntrinsicWidthHeight getWidthHeight() {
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
        NodeMeasuringIntrinsics.IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax0 = this.c;
        J j0 = this.b;
        if(this.d == NodeMeasuringIntrinsics.IntrinsicWidthHeight.Width) {
            int v2 = nodeMeasuringIntrinsics$IntrinsicMinMax0 == NodeMeasuringIntrinsics.IntrinsicMinMax.Max ? j0.maxIntrinsicWidth(c.getMaxHeight-impl(v)) : j0.minIntrinsicWidth(c.getMaxHeight-impl(v));
            if(c.getHasBoundedHeight-impl(v)) {
                v1 = c.getMaxHeight-impl(v);
            }
            return new K0(v2, v1);
        }
        int v3 = nodeMeasuringIntrinsics$IntrinsicMinMax0 == NodeMeasuringIntrinsics.IntrinsicMinMax.Max ? j0.maxIntrinsicHeight(c.getMaxWidth-impl(v)) : j0.minIntrinsicHeight(c.getMaxWidth-impl(v));
        if(c.getHasBoundedWidth-impl(v)) {
            v1 = c.getMaxWidth-impl(v);
        }
        return new K0(v1, v3);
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

