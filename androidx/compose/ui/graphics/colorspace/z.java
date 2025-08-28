package androidx.compose.ui.graphics.colorspace;

public final class z implements q {
    public final int b;
    public final D c;

    public z(D d0, int v) {
        this.b = v;
        this.c = d0;
        super();
    }

    @Override  // androidx.compose.ui.graphics.colorspace.q
    public final double invoke(double f) {
        switch(this.b) {
            case 0: {
                return j.rcpResponse(f, this.c.getA(), this.c.getB(), this.c.getC(), this.c.getD(), this.c.getE(), this.c.getF(), this.c.getGamma());
            }
            case 1: {
                return j.response(f, this.c.getA(), this.c.getB(), this.c.getC(), this.c.getD(), this.c.getGamma());
            }
            case 2: {
                return j.response(f, this.c.getA(), this.c.getB(), this.c.getC(), this.c.getD(), this.c.getE(), this.c.getF(), this.c.getGamma());
            }
            default: {
                return j.rcpResponse(f, this.c.getA(), this.c.getB(), this.c.getC(), this.c.getD(), this.c.getGamma());
            }
        }
    }
}

