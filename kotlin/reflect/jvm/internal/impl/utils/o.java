package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class o implements Iterator {
    public boolean b;

    public abstract void a();

    @Override
    public final boolean hasNext() {
        return !this.b;
    }

    @Override
    public final Object next() {
        if(this.b) {
            throw new NoSuchElementException();
        }
        this.b = true;
        this.a();
        return ((n)this).d.c;
    }
}

