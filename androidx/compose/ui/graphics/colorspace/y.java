package androidx.compose.ui.graphics.colorspace;

import Z7.B;

public final class y implements q {
    public final int b;
    public final Rgb c;

    public y(Rgb rgb0, int v) {
        this.b = v;
        this.c = rgb0;
        super();
    }

    @Override  // androidx.compose.ui.graphics.colorspace.q
    public final double invoke(double f) {
        if(this.b != 0) {
            double f1 = B.coerceIn(f, this.c.e, this.c.f);
            return this.c.n.invoke(f1);
        }
        return B.coerceIn(this.c.k.invoke(f), this.c.e, this.c.f);
    }
}

