package androidx.compose.material3;

import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.node.i;

public final class n0 implements i0 {
    public final o0 b;

    public n0(o0 o00) {
        super();
        this.b = o00;
    }

    @Override  // androidx.compose.ui.graphics.i0
    public final long invoke-0d7_KjU() {
        o0 o00 = this.b;
        long v = o0.access$getColor$p(o00).invoke-0d7_KjU();
        if(v == 16L) {
            L1 l10 = (L1)i.currentValueOf(o00, N1.getLocalRippleConfiguration());
            return l10 == null || l10.getColor-0d7_KjU() == 16L ? ((b0)i.currentValueOf(o00, Z.getLocalContentColor())).unbox-impl() : l10.getColor-0d7_KjU();
        }
        return v;
    }
}

