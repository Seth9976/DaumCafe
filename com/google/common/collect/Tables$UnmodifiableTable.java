package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

class Tables.UnmodifiableTable extends B1 implements Serializable {
    final X6 delegate;
    private static final long serialVersionUID;

    public Tables.UnmodifiableTable(X6 x60) {
        super();
        this.delegate = (X6)j0.checkNotNull(x60);
    }

    @Override  // com.google.common.collect.B1
    public Set cellSet() {
        return Collections.unmodifiableSet(super.cellSet());
    }

    @Override  // com.google.common.collect.B1
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.B1
    public Map column(Object object0) {
        return Collections.unmodifiableMap(super.column(object0));
    }

    @Override  // com.google.common.collect.B1
    public Set columnKeySet() {
        return Collections.unmodifiableSet(super.columnKeySet());
    }

    @Override  // com.google.common.collect.B1
    public Map columnMap() {
        return Collections.unmodifiableMap(T4.transformValues(super.columnMap(), g7.a));
    }

    @Override  // com.google.common.collect.B1
    public X6 delegate() {
        return this.delegate;
    }

    @Override  // com.google.common.collect.w1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.B1
    public Object put(Object object0, Object object1, Object object2) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.B1
    public void putAll(X6 x60) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.B1
    public Object remove(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.B1
    public Map row(Object object0) {
        return Collections.unmodifiableMap(super.row(object0));
    }

    @Override  // com.google.common.collect.B1
    public Set rowKeySet() {
        return Collections.unmodifiableSet(super.rowKeySet());
    }

    @Override  // com.google.common.collect.B1
    public Map rowMap() {
        return Collections.unmodifiableMap(T4.transformValues(super.rowMap(), g7.a));
    }

    @Override  // com.google.common.collect.B1
    public Collection values() {
        return Collections.unmodifiableCollection(super.values());
    }
}

