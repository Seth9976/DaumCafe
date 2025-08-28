package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.d1;
import androidx.compose.ui.w;

public final class l0 implements k0, m0 {
    public static final int $stable;
    public final FlowLayoutOverflowState a;
    public final n0 b;

    public l0(FlowLayoutOverflowState flowLayoutOverflowState0) {
        super();
        this.a = flowLayoutOverflowState0;
        this.b = n0.INSTANCE;
    }

    @Override  // androidx.compose.foundation.layout.m0, androidx.compose.foundation.layout.k0
    public w align(w w0, e e0) {
        return this.b.align(w0, e0);
    }

    @Override  // androidx.compose.foundation.layout.m0, androidx.compose.foundation.layout.k0
    public w alignBy(w w0, l l0) {
        return this.b.alignBy(w0, l0);
    }

    @Override  // androidx.compose.foundation.layout.m0, androidx.compose.foundation.layout.k0
    public w alignBy(w w0, d1 d10) {
        return this.b.alignBy(w0, d10);
    }

    @Override  // androidx.compose.foundation.layout.m0, androidx.compose.foundation.layout.k0
    public w fillMaxColumnWidth(w w0, float f) {
        return this.b.fillMaxColumnWidth(w0, f);
    }

    @Override  // androidx.compose.foundation.layout.k0
    public int getShownItemCount() {
        return this.a.getNoOfItemsShown$foundation_layout_release();
    }

    @Override  // androidx.compose.foundation.layout.k0
    public int getTotalItemCount() {
        return this.a.getItemCount$foundation_layout_release();
    }

    @Override  // androidx.compose.foundation.layout.m0, androidx.compose.foundation.layout.k0
    public w weight(w w0, float f, boolean z) {
        return this.b.weight(w0, f, z);
    }
}

