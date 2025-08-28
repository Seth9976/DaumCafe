package r2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import o2.w;
import s2.c;

public final class n implements c {
    public final e a;
    public final o b;
    public final g c;
    public final b d;
    public final d e;
    public final b f;
    public final b g;
    public final b h;
    public final b i;
    public boolean j;

    public n() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public n(e e0, o o0, g g0, b b0, d d0, b b1, b b2, b b3, b b4) {
        super();
        this.j = false;
        this.a = e0;
        this.b = o0;
        this.c = g0;
        this.d = b0;
        this.e = d0;
        this.h = b1;
        this.i = b2;
        this.f = b3;
        this.g = b4;
    }

    public w createAnimation() {
        return new w(this);
    }

    public e getAnchorPoint() {
        return this.a;
    }

    public b getEndOpacity() {
        return this.i;
    }

    public d getOpacity() {
        return this.e;
    }

    public o getPosition() {
        return this.b;
    }

    public b getRotation() {
        return this.d;
    }

    public g getScale() {
        return this.c;
    }

    public b getSkew() {
        return this.f;
    }

    public b getSkewAngle() {
        return this.g;
    }

    public b getStartOpacity() {
        return this.h;
    }

    public boolean isAutoOrient() {
        return this.j;
    }

    public void setAutoOrient(boolean z) {
        this.j = z;
    }

    @Override  // s2.c
    public n2.d toContent(C c0, j j0, t2.c c1) {
        return null;
    }
}

