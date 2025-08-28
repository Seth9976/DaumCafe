package s2;

import B.e;
import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import n2.d;
import n2.u;
import r2.h;

public final class q implements c {
    public final String a;
    public final int b;
    public final h c;
    public final boolean d;

    public q(String s, int v, h h0, boolean z) {
        super();
        this.a = s;
        this.b = v;
        this.c = h0;
        this.d = z;
    }

    public String getName() {
        return this.a;
    }

    public h getShapePath() {
        return this.c;
    }

    public boolean isHidden() {
        return this.d;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        return new u(c0, c1, this);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ShapePath{name=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", index=");
        return e.r(stringBuilder0, this.b, '}');
    }
}

