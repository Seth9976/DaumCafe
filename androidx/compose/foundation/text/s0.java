package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.M;

public final class s0 implements M {
    public final M a;
    public final int b;
    public final int c;

    public s0(M m0, int v, int v1) {
        super();
        this.a = m0;
        this.b = v;
        this.c = v1;
    }

    @Override  // androidx.compose.ui.text.input.M
    public int originalToTransformed(int v) {
        int v1 = this.a.originalToTransformed(v);
        if(v >= 0 && v <= this.b) {
            t0.access$validateOriginalToTransformed(v1, this.c, v);
        }
        return v1;
    }

    @Override  // androidx.compose.ui.text.input.M
    public int transformedToOriginal(int v) {
        int v1 = this.a.transformedToOriginal(v);
        if(v >= 0 && v <= this.c) {
            t0.access$validateTransformedToOriginal(v1, this.b, v);
        }
        return v1;
    }
}

