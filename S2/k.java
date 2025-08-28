package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import n2.d;
import n2.r;
import r2.b;
import r2.o;

public final class k implements c {
    public final String a;
    public final o b;
    public final o c;
    public final b d;
    public final boolean e;

    public k(String s, o o0, o o1, b b0, boolean z) {
        super();
        this.a = s;
        this.b = o0;
        this.c = o1;
        this.d = b0;
        this.e = z;
    }

    public b getCornerRadius() {
        return this.d;
    }

    public String getName() {
        return this.a;
    }

    public o getPosition() {
        return this.b;
    }

    public o getSize() {
        return this.c;
    }

    public boolean isHidden() {
        return this.e;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        return new r(c0, c1, this);
    }

    @Override
    public String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}

