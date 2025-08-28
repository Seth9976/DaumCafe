package s2;

import B.e;
import android.graphics.Path.FillType;
import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import n2.h;
import r2.a;
import r2.d;

public final class o implements c {
    public final boolean a;
    public final Path.FillType b;
    public final String c;
    public final a d;
    public final d e;
    public final boolean f;

    public o(String s, boolean z, Path.FillType path$FillType0, a a0, d d0, boolean z1) {
        super();
        this.c = s;
        this.a = z;
        this.b = path$FillType0;
        this.d = a0;
        this.e = d0;
        this.f = z1;
    }

    public a getColor() {
        return this.d;
    }

    public Path.FillType getFillType() {
        return this.b;
    }

    public String getName() {
        return this.c;
    }

    public d getOpacity() {
        return this.e;
    }

    public boolean isHidden() {
        return this.f;
    }

    @Override  // s2.c
    public n2.d toContent(C c0, j j0, t2.c c1) {
        return new h(c0, c1, this);
    }

    @Override
    public String toString() {
        return e.s(new StringBuilder("ShapeFill{color=, fillEnabled="), this.a, '}');
    }
}

