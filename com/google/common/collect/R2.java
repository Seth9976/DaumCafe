package com.google.common.collect;

import com.google.common.base.Q;
import java.util.Iterator;

public final class r2 implements Q {
    @Override  // com.google.common.base.Q
    public Object apply(Object object0) {
        return this.apply(((Iterable)object0));
    }

    public Iterator apply(Iterable iterable0) {
        return iterable0.iterator();
    }
}

