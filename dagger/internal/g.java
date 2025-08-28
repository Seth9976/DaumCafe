package dagger.internal;

import I7.a;

public abstract class g {
    public static e asDaggerProvider(a a0) {
        d.checkNotNull(a0);
        return a0 instanceof e ? ((e)a0) : new f(a0);
    }
}

