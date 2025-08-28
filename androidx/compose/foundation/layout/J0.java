package androidx.compose.foundation.layout;

import U7.l;
import kotlin.jvm.internal.s;

public final class j0 extends v0 {
    public static final int $stable;
    public static final FlowColumnOverflow.Companion Companion;
    public static final j0 f;
    public static final j0 g;

    static {
        j0.Companion = new FlowColumnOverflow.Companion(null);
        j0.f = new j0(FlowLayoutOverflow.OverflowType.Visible, null, 30);
        j0.g = new j0(FlowLayoutOverflow.OverflowType.Clip, null, 30);
    }

    public j0(FlowLayoutOverflow.OverflowType flowLayoutOverflow$OverflowType0, int v, int v1, l l0, l l1, s s0) {
        super(flowLayoutOverflow$OverflowType0, v, v1, l0, l1, null);
    }

    public j0(FlowLayoutOverflow.OverflowType flowLayoutOverflow$OverflowType0, l l0, int v) {
        if((v & 8) != 0) {
            l0 = null;
        }
        super(flowLayoutOverflow$OverflowType0, 0, 0, l0, null, null);
    }

    public static final j0 access$getClip$cp() {
        return j0.g;
    }

    public static final j0 access$getVisible$cp() {
        return j0.f;
    }
}

