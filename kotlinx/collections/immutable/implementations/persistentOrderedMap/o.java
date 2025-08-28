package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import V7.a;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class o implements a, Iterator {
    public Object b;
    public final Map c;
    public int d;

    public o(Object object0, Map map0) {
        A.checkNotNullParameter(map0, "hashMap");
        super();
        this.b = object0;
        this.c = map0;
    }

    public final int getIndex$kotlinx_collections_immutable() {
        return this.d;
    }

    public final Object getNextKey$kotlinx_collections_immutable() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.d < this.c.size();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public kotlinx.collections.immutable.implementations.persistentOrderedMap.a next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.c.get(this.b);
        if(object0 == null) {
            throw new ConcurrentModificationException("Hash code of a key (" + this.b + ") has changed after it was added to the persistent map.");
        }
        ++this.d;
        this.b = ((kotlinx.collections.immutable.implementations.persistentOrderedMap.a)object0).getNext();
        return (kotlinx.collections.immutable.implementations.persistentOrderedMap.a)object0;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$kotlinx_collections_immutable(int v) {
        this.d = v;
    }

    public final void setNextKey$kotlinx_collections_immutable(Object object0) {
        this.b = object0;
    }
}

