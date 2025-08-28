package kotlin.collections;

import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.A;

public final class f extends g implements RandomAccess {
    public final g b;
    public final int c;
    public final int d;

    public f(g g0, int v, int v1) {
        A.checkNotNullParameter(g0, "list");
        super();
        this.b = g0;
        this.c = v;
        g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, g0.size());
        this.d = v1 - v;
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.d);
        return this.b.get(this.c + v);
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.d;
    }

    @Override  // kotlin.collections.g
    public List subList(int v, int v1) {
        g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, this.d);
        return new f(this.b, v + this.c, this.c + v1);
    }
}

