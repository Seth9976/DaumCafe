package Tc;

import U7.a;
import java.util.List;
import kotlin.L;

public final class f implements a {
    public final int b;
    public final j c;
    public final List d;

    public f(j j0, List list0, int v) {
        this.b = v;
        this.c = j0;
        this.d = list0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        if(this.b != 0) {
            this.c.a.addAll(this.d);
            return L.INSTANCE;
        }
        this.c.a.removeAll(this.d);
        return L.INSTANCE;
    }
}

