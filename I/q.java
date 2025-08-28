package I;

import H.f;
import java.util.Iterator;
import kotlin.collections.s;

public final class q extends s implements f {
    public static final int $stable = 8;
    public final e b;

    public q(e e0) {
        super();
        this.b = e0;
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
        return new r(this.b.getNode$runtime_release());
    }
}

