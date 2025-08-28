package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

class StandardTable extends V implements Serializable {
    final Map backingMap;
    private transient Set columnKeySet;
    private transient I6 columnMap;
    final E0 factory;
    private transient Map rowMap;
    private static final long serialVersionUID;

    public StandardTable(Map map0, E0 e00) {
        super();
        this.backingMap = map0;
        this.factory = e00;
    }

    @Override  // com.google.common.collect.V
    public Iterator cellIterator() {
        return new y6(this);
    }

    @Override  // com.google.common.collect.V
    public Set cellSet() {
        return super.cellSet();
    }

    @Override  // com.google.common.collect.V
    public void clear() {
        this.backingMap.clear();
    }

    @Override  // com.google.common.collect.V
    public Map column(Object object0) {
        return new D6(this, object0);
    }

    @Override  // com.google.common.collect.V
    public Set columnKeySet() {
        Set set0 = this.columnKeySet;
        if(set0 == null) {
            set0 = new E6(this);
            this.columnKeySet = set0;
        }
        return set0;
    }

    @Override  // com.google.common.collect.V
    public Map columnMap() {
        I6 i60 = this.columnMap;
        if(i60 == null) {
            i60 = new I6(this);
            this.columnMap = i60;
        }
        return i60;
    }

    @Override  // com.google.common.collect.V
    public boolean contains(Object object0, Object object1) {
        return object0 != null && object1 != null && super.contains(object0, object1);
    }

    @Override  // com.google.common.collect.V
    public boolean containsColumn(Object object0) {
        if(object0 == null) {
            return false;
        }
        for(Object object1: this.backingMap.values()) {
            if(T4.g(((Map)object1), object0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    private boolean containsMapping(Object object0, Object object1, Object object2) {
        return object2 != null && object2.equals(this.get(object0, object1));
    }

    @Override  // com.google.common.collect.V
    public boolean containsRow(Object object0) {
        return object0 != null && T4.g(this.backingMap, object0);
    }

    @Override  // com.google.common.collect.V
    public boolean containsValue(Object object0) {
        return object0 != null && super.containsValue(object0);
    }

    public Iterator createColumnKeyIterator() {
        return new k5(this);
    }

    public Map createRowMap() {
        return new O6(this);
    }

    @Override  // com.google.common.collect.V
    public Object get(Object object0, Object object1) {
        return object0 == null || object1 == null ? null : super.get(object0, object1);
    }

    private Map getOrCreate(Object object0) {
        Map map0 = (Map)this.backingMap.get(object0);
        if(map0 == null) {
            map0 = (Map)this.factory.get();
            this.backingMap.put(object0, map0);
        }
        return map0;
    }

    @Override  // com.google.common.collect.V
    public boolean isEmpty() {
        return this.backingMap.isEmpty();
    }

    @Override  // com.google.common.collect.V
    public Object put(Object object0, Object object1, Object object2) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        j0.checkNotNull(object2);
        return this.getOrCreate(object0).put(object1, object2);
    }

    @Override  // com.google.common.collect.V
    public Object remove(Object object0, Object object1) {
        if(object0 != null && object1 != null) {
            Map map0 = (Map)T4.h(this.backingMap, object0);
            if(map0 == null) {
                return null;
            }
            Object object2 = map0.remove(object1);
            if(map0.isEmpty()) {
                this.backingMap.remove(object0);
            }
            return object2;
        }
        return null;
    }

    private Map removeColumn(Object object0) {
        Map map0 = new LinkedHashMap();
        Iterator iterator0 = this.backingMap.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Map.Entry map$Entry0 = (Map.Entry)object1;
            Object object2 = ((Map)map$Entry0.getValue()).remove(object0);
            if(object2 != null) {
                map0.put(map$Entry0.getKey(), object2);
                if(((Map)map$Entry0.getValue()).isEmpty()) {
                    iterator0.remove();
                }
            }
        }
        return map0;
    }

    private boolean removeMapping(Object object0, Object object1, Object object2) {
        if(this.containsMapping(object0, object1, object2)) {
            this.remove(object0, object1);
            return true;
        }
        return false;
    }

    @Override  // com.google.common.collect.V
    public Map row(Object object0) {
        return new L6(this, object0);
    }

    @Override  // com.google.common.collect.V
    public Set rowKeySet() {
        return this.rowMap().keySet();
    }

    @Override  // com.google.common.collect.V
    public Map rowMap() {
        Map map0 = this.rowMap;
        if(map0 == null) {
            map0 = this.createRowMap();
            this.rowMap = map0;
        }
        return map0;
    }

    @Override  // com.google.common.collect.V
    public int size() {
        int v = 0;
        for(Object object0: this.backingMap.values()) {
            v += ((Map)object0).size();
        }
        return v;
    }

    @Override  // com.google.common.collect.V
    public Collection values() {
        return super.values();
    }
}

