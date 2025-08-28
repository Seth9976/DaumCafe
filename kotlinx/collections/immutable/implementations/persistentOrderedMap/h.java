package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import V7.c;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class h implements c, Iterator {
    public Object b;
    public final PersistentOrderedMapBuilder c;
    public Object d;
    public boolean e;
    public int f;
    public int g;

    public h(Object object0, PersistentOrderedMapBuilder persistentOrderedMapBuilder0) {
        A.checkNotNullParameter(persistentOrderedMapBuilder0, "builder");
        super();
        this.b = object0;
        this.c = persistentOrderedMapBuilder0;
        this.d = F8.c.INSTANCE;
        this.f = persistentOrderedMapBuilder0.getHashMapBuilder$kotlinx_collections_immutable().getModCount$kotlinx_collections_immutable();
    }

    public final PersistentOrderedMapBuilder getBuilder$kotlinx_collections_immutable() {
        return this.c;
    }

    public final int getIndex$kotlinx_collections_immutable() {
        return this.g;
    }

    public final Object getLastIteratedKey$kotlinx_collections_immutable() {
        return this.d;
    }

    @Override
    public boolean hasNext() {
        return this.g < this.c.size();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public a next() {
        PersistentOrderedMapBuilder persistentOrderedMapBuilder0 = this.c;
        if(persistentOrderedMapBuilder0.getHashMapBuilder$kotlinx_collections_immutable().getModCount$kotlinx_collections_immutable() != this.f) {
            throw new ConcurrentModificationException();
        }
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.d = this.b;
        this.e = true;
        ++this.g;
        Object object0 = persistentOrderedMapBuilder0.getHashMapBuilder$kotlinx_collections_immutable().get(this.b);
        if(object0 == null) {
            throw new ConcurrentModificationException("Hash code of a key (" + this.b + ") has changed after it was added to the persistent map.");
        }
        this.b = ((a)object0).getNext();
        return (a)object0;
    }

    @Override
    public void remove() {
        if(!this.e) {
            throw new IllegalStateException();
        }
        Object object0 = this.d;
        M.asMutableMap(this.c).remove(object0);
        this.d = null;
        this.e = false;
        this.f = this.c.getHashMapBuilder$kotlinx_collections_immutable().getModCount$kotlinx_collections_immutable();
        --this.g;
    }

    public final void setIndex$kotlinx_collections_immutable(int v) {
        this.g = v;
    }

    public final void setLastIteratedKey$kotlinx_collections_immutable(Object object0) {
        this.d = object0;
    }
}

