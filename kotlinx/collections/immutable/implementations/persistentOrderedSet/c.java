package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import V7.a;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public class c implements a, Iterator {
    public Object b;
    public final Map c;
    public int d;

    public c(Object object0, Map map0) {
        A.checkNotNullParameter(map0, "map");
        super();
        this.b = object0;
        this.c = map0;
    }

    public final int getIndex$kotlinx_collections_immutable() {
        return this.d;
    }

    public final Map getMap$kotlinx_collections_immutable() {
        return this.c;
    }

    @Override
    public boolean hasNext() {
        return this.d < this.c.size();
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.b;
        ++this.d;
        Object object1 = this.c.get(object0);
        if(object1 == null) {
            throw new ConcurrentModificationException("Hash code of an element (" + object0 + ") has changed after it was added to the persistent set.");
        }
        this.b = ((kotlinx.collections.immutable.implementations.persistentOrderedSet.a)object1).getNext();
        return object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$kotlinx_collections_immutable(int v) {
        this.d = v;
    }
}

