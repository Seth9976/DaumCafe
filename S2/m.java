package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import n2.d;
import n2.t;
import r2.o;

public final class m implements c {
    public final String a;
    public final o b;

    public m(String s, o o0) {
        super();
        this.a = s;
        this.b = o0;
    }

    public o getCornerRadius() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        return new t(c0, c1, this);
    }
}

