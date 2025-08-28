package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public abstract class V implements X6 {
    private transient Set cellSet;
    private transient Collection values;

    public V() {
        super();
    }

    public abstract Iterator cellIterator();

    @Override  // com.google.common.collect.X6
    public Set cellSet() {
        Set set0 = this.cellSet;
        if(set0 == null) {
            set0 = this.createCellSet();
            this.cellSet = set0;
        }
        return set0;
    }

    @Override  // com.google.common.collect.X6
    public void clear() {
        S2.b(this.cellSet().iterator());
    }

    @Override  // com.google.common.collect.X6
    public abstract Map column(Object arg1);

    @Override  // com.google.common.collect.X6
    public Set columnKeySet() {
        return this.columnMap().keySet();
    }

    @Override  // com.google.common.collect.X6
    public abstract Map columnMap();

    @Override  // com.google.common.collect.X6
    public boolean contains(Object object0, Object object1) {
        Map map0 = (Map)T4.h(this.rowMap(), object0);
        return map0 != null && T4.g(map0, object1);
    }

    @Override  // com.google.common.collect.X6
    public boolean containsColumn(Object object0) {
        return T4.g(this.columnMap(), object0);
    }

    @Override  // com.google.common.collect.X6
    public boolean containsRow(Object object0) {
        return T4.g(this.rowMap(), object0);
    }

    @Override  // com.google.common.collect.X6
    public boolean containsValue(Object object0) {
        for(Object object1: this.rowMap().values()) {
            if(((Map)object1).containsValue(object0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public Set createCellSet() {
        return new T(this);
    }

    public Collection createValues() {
        return new U(this);
    }

    @Override  // com.google.common.collect.X6
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return object0 instanceof X6 ? this.cellSet().equals(((X6)object0).cellSet()) : false;
    }

    @Override  // com.google.common.collect.X6
    public Object get(Object object0, Object object1) {
        Map map0 = (Map)T4.h(this.rowMap(), object0);
        return map0 == null ? null : T4.h(map0, object1);
    }

    @Override  // com.google.common.collect.X6
    public int hashCode() {
        return this.cellSet().hashCode();
    }

    @Override  // com.google.common.collect.X6
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override  // com.google.common.collect.X6
    public Object put(Object object0, Object object1, Object object2) {
        return this.row(object0).put(object1, object2);
    }

    @Override  // com.google.common.collect.X6
    public void putAll(X6 x60) {
        for(Object object0: x60.cellSet()) {
            this.put(((W6)object0).getRowKey(), ((W6)object0).getColumnKey(), ((W6)object0).getValue());
        }
    }

    @Override  // com.google.common.collect.X6
    public Object remove(Object object0, Object object1) {
        Map map0 = (Map)T4.h(this.rowMap(), object0);
        if(map0 != null) {
            j0.checkNotNull(map0);
            try {
                return map0.remove(object1);
            }
            catch(ClassCastException | NullPointerException unused_ex) {
            }
        }
        return null;
    }

    @Override  // com.google.common.collect.X6
    public abstract Map row(Object arg1);

    @Override  // com.google.common.collect.X6
    public Set rowKeySet() {
        return this.rowMap().keySet();
    }

    @Override  // com.google.common.collect.X6
    public abstract Map rowMap();

    @Override  // com.google.common.collect.X6
    public abstract int size();

    @Override
    public String toString() {
        return this.rowMap().toString();
    }

    @Override  // com.google.common.collect.X6
    public Collection values() {
        Collection collection0 = this.values;
        if(collection0 == null) {
            collection0 = this.createValues();
            this.values = collection0;
        }
        return collection0;
    }

    public Iterator valuesIterator() {
        return new S(this.cellSet().iterator(), 0);
    }
}

