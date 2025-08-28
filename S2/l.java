package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import n2.d;
import n2.s;
import r2.b;
import r2.n;

public final class l implements c {
    public final String a;
    public final b b;
    public final b c;
    public final n d;
    public final boolean e;

    public l(String s, b b0, b b1, n n0, boolean z) {
        super();
        this.a = s;
        this.b = b0;
        this.c = b1;
        this.d = n0;
        this.e = z;
    }

    public b getCopies() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public b getOffset() {
        return this.c;
    }

    public n getTransform() {
        return this.d;
    }

    public boolean isHidden() {
        return this.e;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        return new s(c0, c1, this);
    }
}

