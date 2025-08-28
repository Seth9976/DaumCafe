package kotlin.reflect.jvm.internal.impl.utils;

import V7.c;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class s implements c, Iterator {
    public final Object b;
    public boolean c;

    public s(Object object0) {
        super();
        this.b = object0;
        this.c = true;
    }

    @Override
    public boolean hasNext() {
        return this.c;
    }

    @Override
    public Object next() {
        if(!this.c) {
            throw new NoSuchElementException();
        }
        this.c = false;
        return this.b;
    }

    public Void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void remove() {
        this.remove();
    }
}

