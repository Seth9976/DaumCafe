package androidx.compose.material3;

import U7.l;
import androidx.compose.foundation.layout.X0;
import androidx.compose.ui.f;
import androidx.compose.ui.layout.I;
import androidx.compose.ui.w;

public final class m1 implements X0, l1 {
    public final X0 a;

    public m1(X0 x00) {
        super();
        this.a = x00;
    }

    @Override  // androidx.compose.material3.l1, androidx.compose.foundation.layout.X0
    public w align(w w0, f f0) {
        return this.a.align(w0, f0);
    }

    @Override  // androidx.compose.material3.l1, androidx.compose.foundation.layout.X0
    public w alignBy(w w0, l l0) {
        return this.a.alignBy(w0, l0);
    }

    @Override  // androidx.compose.material3.l1, androidx.compose.foundation.layout.X0
    public w alignBy(w w0, I i0) {
        return this.a.alignBy(w0, i0);
    }

    @Override  // androidx.compose.material3.l1, androidx.compose.foundation.layout.X0
    public w alignByBaseline(w w0) {
        return this.a.alignByBaseline(w0);
    }

    @Override  // androidx.compose.material3.l1, androidx.compose.foundation.layout.X0
    public w weight(w w0, float f, boolean z) {
        return this.a.weight(w0, f, z);
    }
}

