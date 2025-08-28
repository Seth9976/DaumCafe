package io.reactivex.internal.schedulers;

import A7.o;

public final class x implements o {
    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(((String)object0));
    }

    public String apply(String s) {
        return System.getProperty(s);
    }
}

