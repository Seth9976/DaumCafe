package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class f implements Iterator {
    public final Iterator b;
    public final Iterator c;

    public f(Iterator iterator0, Iterator iterator1) {
        super();
        this.b = iterator0;
        this.c = iterator1;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean hasNext() {
        return this.b.hasNext() ? true : this.c.hasNext();
    }

    @Override
    public final Object next() {
        Iterator iterator0 = this.b;
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            return new t(((Integer)object0).toString());
        }
        Iterator iterator1 = this.c;
        if(!iterator1.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object1 = iterator1.next();
        return new t(((String)object1));
    }
}

