package androidx.compose.foundation.layout;

import g0.c;
import kotlin.jvm.internal.s;

public final class q0 {
    public static final int $stable = 8;
    public final int a;
    public final FlowLayoutOverflowState b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;

    public q0(int v, FlowLayoutOverflowState flowLayoutOverflowState0, long v1, int v2, int v3, int v4, s s0) {
        super();
        this.a = v;
        this.b = flowLayoutOverflowState0;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        this.f = v4;
    }

    public final o0 getWrapEllipsisInfo(p0 p00, boolean z, int v, int v1, int v2, int v3) {
        if(!p00.isLastItemInContainer()) {
            return null;
        }
        o0 o00 = this.b.ellipsisInfo$foundation_layout_release(z, v, v1);
        if(o00 == null) {
            return null;
        }
        o00.setPlaceEllipsisOnLastContentLine(v >= 0 && (v3 == 0 || v2 - androidx.collection.s.getFirst-impl(o00.getEllipsisSize-OO21N7I()) >= 0 && v3 < this.a));
        return o00;
    }

    public final p0 getWrapInfo-OpUlnko(boolean z, int v, long v1, androidx.collection.s s0, int v2, int v3, int v4, boolean z1, boolean z2) {
        if(s0 == null) {
            return new p0(true, true);
        }
        FlowLayoutOverflowState flowLayoutOverflowState0 = this.b;
        if(flowLayoutOverflowState0.getType$foundation_layout_release() != FlowLayoutOverflow.OverflowType.Visible && (v2 >= this.d || androidx.collection.s.getSecond-impl(v1) - androidx.collection.s.getSecond-impl(s0.unbox-impl()) < 0)) {
            return new p0(true, true);
        }
        int v5 = this.e;
        int v6 = this.f;
        long v7 = this.c;
        int v8 = this.a;
        if(v != 0 && (v >= v8 || androidx.collection.s.getFirst-impl(v1) - androidx.collection.s.getFirst-impl(s0.unbox-impl()) < 0)) {
            return z1 ? new p0(true, true) : new p0(true, this.getWrapInfo-OpUlnko(z, 0, androidx.collection.s.constructor-impl(c.getMaxWidth-impl(v7), androidx.collection.s.getSecond-impl(v1) - v6 - v4), androidx.collection.s.box-impl(androidx.collection.s.constructor-impl(androidx.collection.s.getFirst-impl(s0.unbox-impl()) - v5, androidx.collection.s.getSecond-impl(s0.unbox-impl()))), v2 + 1, v3 + v4, 0, true, false).isLastItemInContainer());
        }
        int v9 = Math.max(v4, androidx.collection.s.getSecond-impl(s0.unbox-impl())) + v3;
        androidx.collection.s s1 = z2 ? null : flowLayoutOverflowState0.ellipsisSize-F35zm-w$foundation_layout_release(z, v2, v9);
        if(s1 != null) {
            s1.unbox-impl();
            if(v + 1 >= v8 || androidx.collection.s.getFirst-impl(v1) - androidx.collection.s.getFirst-impl(s0.unbox-impl()) - v5 - androidx.collection.s.getFirst-impl(s1.unbox-impl()) < 0) {
                if(z2) {
                    return new p0(true, true);
                }
                p0 p00 = this.getWrapInfo-OpUlnko(false, 0, androidx.collection.s.constructor-impl(c.getMaxWidth-impl(v7), androidx.collection.s.getSecond-impl(v1) - v6 - Math.max(v4, androidx.collection.s.getSecond-impl(s0.unbox-impl()))), s1, v2 + 1, v9, 0, true, true);
                return new p0(p00.isLastItemInContainer(), p00.isLastItemInContainer());
            }
        }
        return new p0(false, false);
    }
}

