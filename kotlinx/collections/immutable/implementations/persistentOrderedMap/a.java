package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import F8.c;

public final class a {
    public final Object a;
    public final Object b;
    public final Object c;

    public a(Object object0) {
        this(object0, c.INSTANCE, c.INSTANCE);
    }

    public a(Object object0, Object object1) {
        this(object0, object1, c.INSTANCE);
    }

    public a(Object object0, Object object1, Object object2) {
        super();
        this.a = object0;
        this.b = object1;
        this.c = object2;
    }

    public final boolean getHasNext() {
        return this.c != c.INSTANCE;
    }

    public final boolean getHasPrevious() {
        return this.b != c.INSTANCE;
    }

    public final Object getNext() {
        return this.c;
    }

    public final Object getPrevious() {
        return this.b;
    }

    public final Object getValue() {
        return this.a;
    }

    public final a withNext(Object object0) {
        return new a(this.a, this.b, object0);
    }

    public final a withPrevious(Object object0) {
        return new a(this.a, object0, this.c);
    }

    public final a withValue(Object object0) {
        return new a(object0, this.b, this.c);
    }
}

