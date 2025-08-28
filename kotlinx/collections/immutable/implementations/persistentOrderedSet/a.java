package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import F8.c;

public final class a {
    public final Object a;
    public final Object b;

    public a() {
        this(c.INSTANCE, c.INSTANCE);
    }

    public a(Object object0) {
        this(object0, c.INSTANCE);
    }

    public a(Object object0, Object object1) {
        super();
        this.a = object0;
        this.b = object1;
    }

    public final boolean getHasNext() {
        return this.b != c.INSTANCE;
    }

    public final boolean getHasPrevious() {
        return this.a != c.INSTANCE;
    }

    public final Object getNext() {
        return this.b;
    }

    public final Object getPrevious() {
        return this.a;
    }

    public final a withNext(Object object0) {
        return new a(this.a, object0);
    }

    public final a withPrevious(Object object0) {
        return new a(object0, this.b);
    }
}

