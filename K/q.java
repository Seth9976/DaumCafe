package K;

import V7.a;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

public final class q implements a, Iterator {
    public static final int $stable = 8;
    public Object b;
    public final Map c;
    public int d;

    public q(Object object0, Map map0) {
        super();
        this.b = object0;
        this.c = map0;
    }

    public final int getIndex$runtime_release() {
        return this.d;
    }

    public final Object getNextKey$runtime_release() {
        return this.b;
    }

    @Override
    public boolean hasNext() {
        return this.d < this.c.size();
    }

    public K.a next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.c.get(this.b);
        if(object0 == null) {
            throw new ConcurrentModificationException("Hash code of a key (" + this.b + ") has changed after it was added to the persistent map.");
        }
        ++this.d;
        this.b = ((K.a)object0).getNext();
        return (K.a)object0;
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void setIndex$runtime_release(int v) {
        this.d = v;
    }

    public final void setNextKey$runtime_release(Object object0) {
        this.b = object0;
    }
}

