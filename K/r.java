package K;

import H.b;
import java.util.Iterator;
import kotlin.collections.a;

public final class r extends a implements b {
    public static final int $stable = 8;
    public final d b;

    public r(d d0) {
        super();
        this.b = d0;
    }

    @Override  // kotlin.collections.a
    public boolean contains(Object object0) {
        return this.b.containsValue(object0);
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return this.b.size();
    }

    @Override  // kotlin.collections.a
    public Iterator iterator() {
        return new s(this.b);
    }
}

