package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.d1;
import androidx.compose.ui.w;

public final class n0 implements G, m0 {
    public static final int $stable;
    public static final n0 INSTANCE;
    public final H a;

    static {
        n0.INSTANCE = new n0();
    }

    public n0() {
        super();
        this.a = H.INSTANCE;
    }

    @Override  // androidx.compose.foundation.layout.G, androidx.compose.foundation.layout.m0
    public w align(w w0, e e0) {
        return this.a.align(w0, e0);
    }

    @Override  // androidx.compose.foundation.layout.G, androidx.compose.foundation.layout.m0
    public w alignBy(w w0, l l0) {
        return this.a.alignBy(w0, l0);
    }

    @Override  // androidx.compose.foundation.layout.G, androidx.compose.foundation.layout.m0
    public w alignBy(w w0, d1 d10) {
        return this.a.alignBy(w0, d10);
    }

    @Override  // androidx.compose.foundation.layout.m0
    public w fillMaxColumnWidth(w w0, float f) {
        if(Double.compare(f, 0.0) < 0) {
            throw new IllegalArgumentException(("invalid fraction " + f + "; must be greater than or equal to zero").toString());
        }
        if(((double)f) > 1.0) {
            throw new IllegalArgumentException(("invalid fraction " + f + "; must not be greater than 1.0").toString());
        }
        return w0.then(new FillCrossAxisSizeElement(f));
    }

    @Override  // androidx.compose.foundation.layout.G, androidx.compose.foundation.layout.m0
    public w weight(w w0, float f, boolean z) {
        return this.a.weight(w0, f, z);
    }
}

