package kotlin.collections;

import java.util.Iterator;
import java.util.Set;

public abstract class s extends a implements Set {
    public static final r Companion;

    static {
        s.Companion = new r(null);
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof Set ? s.Companion.setEquals$kotlin_stdlib(this, ((Set)object0)) : false;
    }

    @Override
    public int hashCode() {
        return s.Companion.unorderedHashCode$kotlin_stdlib(this);
    }

    @Override  // kotlin.collections.a
    public Iterator iterator() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

