package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

class Multimaps.UnmodifiableMultimap extends t1 implements Serializable {
    final U4 delegate;
    transient Collection entries;
    transient Set keySet;
    transient j5 keys;
    transient Map map;
    private static final long serialVersionUID;
    transient Collection values;

    public Multimaps.UnmodifiableMultimap(U4 u40) {
        super();
        this.delegate = (U4)j0.checkNotNull(u40);
    }

    @Override  // com.google.common.collect.t1
    public Map asMap() {
        Map map0 = this.map;
        if(map0 == null) {
            map0 = Collections.unmodifiableMap(T4.transformValues(this.delegate.asMap(), new g5()));  // 初始化器: Ljava/lang/Object;-><init>()V
            this.map = map0;
        }
        return map0;
    }

    @Override  // com.google.common.collect.t1
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.t1
    public U4 delegate() {
        return this.delegate;
    }

    @Override  // com.google.common.collect.w1
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.t1
    public Collection entries() {
        Collection collection0 = this.entries;
        if(collection0 == null) {
            Collection collection1 = this.delegate.entries();
            O4 o40 = collection1 instanceof Set ? new P4(Collections.unmodifiableSet(((Set)collection1))) : new O4(Collections.unmodifiableCollection(collection1));  // 初始化器: Lcom/google/common/collect/O4;-><init>(Ljava/util/Collection;)V
            collection0 = o40;
            this.entries = collection0;
        }
        return collection0;
    }

    @Override  // com.google.common.collect.t1
    public Collection get(Object object0) {
        return h5.a(this.delegate.get(object0));
    }

    @Override  // com.google.common.collect.t1
    public Set keySet() {
        Set set0 = this.keySet;
        if(set0 == null) {
            set0 = Collections.unmodifiableSet(this.delegate.keySet());
            this.keySet = set0;
        }
        return set0;
    }

    @Override  // com.google.common.collect.t1
    public j5 keys() {
        j5 j50 = this.keys;
        if(j50 == null) {
            j50 = y5.unmodifiableMultiset(this.delegate.keys());
            this.keys = j50;
        }
        return j50;
    }

    @Override  // com.google.common.collect.t1
    public boolean put(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.t1
    public boolean putAll(U4 u40) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.t1
    public boolean putAll(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.t1
    public boolean remove(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.t1
    public Collection removeAll(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.t1
    public Collection replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.t1
    public Collection values() {
        Collection collection0 = this.values;
        if(collection0 == null) {
            collection0 = Collections.unmodifiableCollection(this.delegate.values());
            this.values = collection0;
        }
        return collection0;
    }
}

