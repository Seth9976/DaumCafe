package D8;

import java.util.List;
import kotlin.collections.g;
import kotlin.jvm.internal.A;

public final class d extends g implements e {
    public final e b;
    public final int c;
    public final int d;

    public d(e e0, int v, int v1) {
        A.checkNotNullParameter(e0, "source");
        super();
        this.b = e0;
        this.c = v;
        F8.d.checkRangeIndexes$kotlinx_collections_immutable(v, v1, e0.size());
        this.d = v1 - v;
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        F8.d.checkElementIndex$kotlinx_collections_immutable(v, this.d);
        return this.b.get(this.c + v);
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.d;
    }

    @Override  // D8.e
    public e subList(int v, int v1) {
        F8.d.checkRangeIndexes$kotlinx_collections_immutable(v, v1, this.d);
        return new d(this.b, v + this.c, this.c + v1);
    }

    @Override  // kotlin.collections.g
    public List subList(int v, int v1) {
        return this.subList(v, v1);
    }
}

