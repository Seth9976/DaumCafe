package androidx.compose.ui.layout;

import O.r;

public final class z implements B {
    @Override  // androidx.compose.ui.layout.B
    public long computeScaleFactor-H7hwNQA(long v, long v1) {
        if(r.getWidth-impl(v) <= r.getWidth-impl(v1) && r.getHeight-impl(v) <= r.getHeight-impl(v1)) {
            return V0.ScaleFactor(1.0f, 1.0f);
        }
        float f = C.access$computeFillMinDimension-iLBOSCw(v, v1);
        return V0.ScaleFactor(f, f);
    }
}

