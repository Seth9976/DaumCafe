package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

class Synchronized.SynchronizedMultimap extends Synchronized.SynchronizedObject implements U4 {
    transient Map asMap;
    transient Collection entries;
    transient Set keySet;
    transient j5 keys;
    private static final long serialVersionUID;
    transient Collection valuesCollection;

    public Synchronized.SynchronizedMultimap(U4 u40, Object object0) {
        super(u40, object0);
    }

    @Override  // com.google.common.collect.U4
    public Map asMap() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.asMap == null) {
                this.asMap = new Synchronized.SynchronizedAsMap(this.delegate().asMap(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.asMap;
    }

    @Override  // com.google.common.collect.U4
    public void clear() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            this.delegate().clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.google.common.collect.U4
    public boolean containsEntry(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsEntry(object0, object1);
    }

    @Override  // com.google.common.collect.U4
    public boolean containsKey(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsKey(object0);
    }

    @Override  // com.google.common.collect.U4
    public boolean containsValue(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsValue(object0);
    }

    public U4 delegate() {
        return (U4)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedObject
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.U4
    public Collection entries() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.entries == null) {
                Collection collection0 = this.delegate().entries();
                this.entries = V6.c(this.mutex, collection0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.entries;
    }

    @Override  // com.google.common.collect.U4
    public boolean equals(Object object0) {
        Object object1;
        if(object0 == this) {
            return true;
        }
        try {
            object1 = this.mutex;
            return this.delegate().equals(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
    }

    @Override  // com.google.common.collect.U4
    public Collection get(Object object0) {
        Collection collection0;
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            collection0 = this.delegate().get(object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        return V6.c(this.mutex, collection0);
    }

    @Override  // com.google.common.collect.U4
    public int hashCode() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().hashCode();
    }

    @Override  // com.google.common.collect.U4
    public boolean isEmpty() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().isEmpty();
    }

    @Override  // com.google.common.collect.U4
    public Set keySet() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.keySet == null) {
                this.keySet = V6.b(this.delegate().keySet(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.keySet;
    }

    @Override  // com.google.common.collect.U4
    public j5 keys() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.keys == null) {
                j5 j50 = this.delegate().keys();
                Object object1 = this.mutex;
                if(!(j50 instanceof Synchronized.SynchronizedMultiset) && !(j50 instanceof ImmutableMultiset)) {
                    j50 = new Synchronized.SynchronizedMultiset(j50, object1);
                }
                this.keys = j50;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.keys;
    }

    @Override  // com.google.common.collect.U4
    public boolean put(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().put(object0, object1);
    }

    @Override  // com.google.common.collect.U4
    public boolean putAll(U4 u40) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().putAll(u40);
    }

    @Override  // com.google.common.collect.U4
    public boolean putAll(Object object0, Iterable iterable0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().putAll(object0, iterable0);
    }

    @Override  // com.google.common.collect.U4
    public boolean remove(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().remove(object0, object1);
    }

    @Override  // com.google.common.collect.U4
    public Collection removeAll(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeAll(object0);
    }

    @Override  // com.google.common.collect.U4
    public Collection replaceValues(Object object0, Iterable iterable0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.U4
    public int size() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().size();
    }

    @Override  // com.google.common.collect.U4
    public Collection values() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.valuesCollection == null) {
                this.valuesCollection = new Synchronized.SynchronizedCollection(this.delegate().values(), this.mutex, null);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.valuesCollection;
    }
}

