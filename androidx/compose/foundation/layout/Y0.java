package androidx.compose.foundation.layout;

import U7.l;
import kotlin.jvm.internal.s;

public final class y0 extends v0 {
    public static final int $stable;
    public static final FlowRowOverflow.Companion Companion;
    public static final y0 f;
    public static final y0 g;

    static {
        y0.Companion = new FlowRowOverflow.Companion(null);
        y0.f = new y0(FlowLayoutOverflow.OverflowType.Visible, null, 30);
        y0.g = new y0(FlowLayoutOverflow.OverflowType.Clip, null, 30);
    }

    public y0(FlowLayoutOverflow.OverflowType flowLayoutOverflow$OverflowType0, int v, int v1, l l0, l l1, s s0) {
        super(flowLayoutOverflow$OverflowType0, v, v1, l0, l1, null);
    }

    public y0(FlowLayoutOverflow.OverflowType flowLayoutOverflow$OverflowType0, l l0, int v) {
        if((v & 8) != 0) {
            l0 = null;
        }
        super(flowLayoutOverflow$OverflowType0, 0, 0, l0, null, null);
    }

    public static final y0 access$getClip$cp() {
        return y0.g;
    }

    public static final y0 access$getVisible$cp() {
        return y0.f;
    }
}

