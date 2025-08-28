package I;

import H.b;
import java.util.Iterator;
import kotlin.collections.a;

public final class s extends a implements b {
    public static final int $stable = 8;
    public final e b;

    public s(e e0) {
        super();
        this.b = e0;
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
        return new t(this.b.getNode$runtime_release());
    }
}

