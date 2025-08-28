package com.google.common.collect;

import com.google.common.base.Q;
import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class d7 extends V {
    public final X6 b;
    public final Q c;

    public d7(X6 x60, Q q0) {
        super();
        this.b = (X6)j0.checkNotNull(x60);
        this.c = (Q)j0.checkNotNull(q0);
    }

    @Override  // com.google.common.collect.V
    public final Iterator cellIterator() {
        return S2.transform(this.b.cellSet().iterator(), new a7(this));
    }

    @Override  // com.google.common.collect.V
    public void clear() {
        this.b.clear();
    }

    @Override  // com.google.common.collect.V
    public Map column(Object object0) {
        return T4.transformValues(this.b.column(object0), this.c);
    }

    @Override  // com.google.common.collect.V
    public Set columnKeySet() {
        return this.b.columnKeySet();
    }

    @Override  // com.google.common.collect.V
    public Map columnMap() {
        c7 c70 = new c7(this);
        return T4.transformValues(this.b.columnMap(), c70);
    }

    @Override  // com.google.common.collect.V
    public boolean contains(Object object0, Object object1) {
        return this.b.contains(object0, object1);
    }

    @Override  // com.google.common.collect.V
    public final Collection createValues() {
        return n0.transform(this.b.values(), this.c);
    }

    @Override  // com.google.common.collect.V
    public Object get(Object object0, Object object1) {
        if(this.contains(object0, object1)) {
            Object object2 = this.b.get(object0, object1);
            return this.c.apply(object2);
        }
        return null;
    }

    @Override  // com.google.common.collect.V
    public Object put(Object object0, Object object1, Object object2) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.V
    public void putAll(X6 x60) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.V
    public Object remove(Object object0, Object object1) {
        if(this.contains(object0, object1)) {
            Object object2 = this.b.remove(object0, object1);
            return this.c.apply(object2);
        }
        return null;
    }

    @Override  // com.google.common.collect.V
    public Map row(Object object0) {
        return T4.transformValues(this.b.row(object0), this.c);
    }

    @Override  // com.google.common.collect.V
    public Set rowKeySet() {
        return this.b.rowKeySet();
    }

    @Override  // com.google.common.collect.V
    public Map rowMap() {
        b7 b70 = new b7(this);
        return T4.transformValues(this.b.rowMap(), b70);
    }

    @Override  // com.google.common.collect.V
    public int size() {
        return this.b.size();
    }
}

