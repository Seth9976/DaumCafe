package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.H;
import androidx.compose.ui.node.Z0;
import androidx.compose.ui.v;
import g0.e;

public final class k extends v implements Z0 {
    public static final int $stable = 8;
    public H o;
    public H p;
    public H q;

    public k(H h0, H h1, H h2) {
        super();
        this.o = h0;
        this.p = h1;
        this.q = h2;
    }

    public final H getFadeInSpec() {
        return this.o;
    }

    public final H getFadeOutSpec() {
        return this.q;
    }

    public final H getPlacementSpec() {
        return this.p;
    }

    @Override  // androidx.compose.ui.node.Z0
    public Object modifyParentData(e e0, Object object0) {
        return this;
    }

    public final void setFadeInSpec(H h0) {
        this.o = h0;
    }

    public final void setFadeOutSpec(H h0) {
        this.q = h0;
    }

    public final void setPlacementSpec(H h0) {
        this.p = h0;
    }
}

