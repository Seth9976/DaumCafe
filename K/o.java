package K;

import H.f;
import java.util.Iterator;
import kotlin.collections.s;

public final class o extends s implements f {
    public static final int $stable = 8;
    public final d b;

    public o(d d0) {
        super();
        this.b = d0;
    }

    @Override  // kotlin.collections.a
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return this.b.size();
    }

    @Override  // kotlin.collections.s
    public Iterator iterator() {
        return new p(this.b);
    }
}

