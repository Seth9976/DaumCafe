package io.reactivex.internal.functions;

import A7.c;
import A7.o;

public final class b implements o {
    public final c b;

    public b(c c0) {
        super();
        this.b = c0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(((Object[])object0));
    }

    public Object apply(Object[] arr_object) {
        if(arr_object.length != 2) {
            throw new IllegalArgumentException("Array of size 2 expected but got " + arr_object.length);
        }
        return this.b.apply(arr_object[0], arr_object[1]);
    }
}

