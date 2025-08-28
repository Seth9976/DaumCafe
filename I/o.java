package I;

import H.f;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.collections.s;
import kotlin.jvm.internal.A;

public final class o extends s implements f {
    public static final int $stable = 8;
    public final e b;

    public o(e e0) {
        super();
        this.b = e0;
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof Map.Entry ? this.contains(((Map.Entry)object0)) : false;
    }

    public boolean contains(Map.Entry map$Entry0) {
        if(!(map$Entry0 instanceof Map.Entry)) {
            return false;
        }
        Object object0 = map$Entry0.getKey();
        Object object1 = this.b.get(object0);
        return object1 == null ? map$Entry0.getValue() == null && this.b.containsKey(map$Entry0.getKey()) : A.areEqual(object1, map$Entry0.getValue());
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return this.b.size();
    }

    @Override  // kotlin.collections.s
    public Iterator iterator() {
        return new p(this.b.getNode$runtime_release());
    }
}

