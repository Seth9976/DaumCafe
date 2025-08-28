package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.List;

public final class d5 extends f5 implements h3 {
    @Override  // com.google.common.collect.f5
    public final Collection a(Object object0, Collection collection0) {
        j0.checkNotNull(this.c);
        return p3.transform(((List)collection0), new Y3(this.c, object0));
    }

    @Override  // com.google.common.collect.f5, com.google.common.collect.h3
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.h3
    public List get(Object object0) {
        List list0 = (List)this.b.get(object0);
        j0.checkNotNull(this.c);
        return p3.transform(list0, new Y3(this.c, object0));
    }

    @Override  // com.google.common.collect.f5, com.google.common.collect.h3
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.h3
    public List removeAll(Object object0) {
        List list0 = (List)this.b.removeAll(object0);
        j0.checkNotNull(this.c);
        return p3.transform(list0, new Y3(this.c, object0));
    }

    @Override  // com.google.common.collect.f5, com.google.common.collect.h3
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.h3
    public List replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }
}

