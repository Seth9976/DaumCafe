package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import n2.d;
import n2.g;
import r2.f;
import r2.o;

public final class b implements c {
    public final String a;
    public final o b;
    public final f c;
    public final boolean d;
    public final boolean e;

    public b(String s, o o0, f f0, boolean z, boolean z1) {
        super();
        this.a = s;
        this.b = o0;
        this.c = f0;
        this.d = z;
        this.e = z1;
    }

    public String getName() {
        return this.a;
    }

    public o getPosition() {
        return this.b;
    }

    public f getSize() {
        return this.c;
    }

    public boolean isHidden() {
        return this.e;
    }

    public boolean isReversed() {
        return this.d;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        return new g(c0, c1, this);
    }
}

