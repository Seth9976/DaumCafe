package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Iterator;
import java.util.Map.Entry;

public final class h4 extends x7 {
    public final Iterator b;

    public h4(Iterator iterator0) {
        super();
        this.b = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        Object object0 = this.b.next();
        j0.checkNotNull(((Map.Entry)object0));
        return new g4(((Map.Entry)object0));
    }
}

