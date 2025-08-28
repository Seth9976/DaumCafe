package hd;

import U7.a;
import U7.l;
import kotlin.L;

public final class f implements a {
    public final int b;
    public final l c;
    public final String d;

    public f(int v, String s, l l0) {
        this.b = v;
        this.c = l0;
        this.d = s;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.invoke(this.d);
            return L.INSTANCE;
        }
        this.c.invoke(this.d);
        return L.INSTANCE;
    }
}

