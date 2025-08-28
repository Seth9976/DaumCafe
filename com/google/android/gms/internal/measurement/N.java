package com.google.android.gms.internal.measurement;

import java.util.Iterator;

public final class n implements Iterator {
    public final Iterator b;

    public n(Iterator iterator0) {
        super();
        this.b = iterator0;
    }

    @Override
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public final Object next() {
        Object object0 = this.b.next();
        return new t(((String)object0));
    }
}

