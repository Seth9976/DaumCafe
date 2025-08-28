package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

final class Synchronized.SynchronizedTable extends Synchronized.SynchronizedObject implements X6 {
    public Synchronized.SynchronizedTable(X6 x60, Object object0) {
        super(x60, object0);
    }

    @Override  // com.google.common.collect.X6
    public Set cellSet() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSet(this.delegate().cellSet(), this.mutex);
    }

    @Override  // com.google.common.collect.X6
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

    @Override  // com.google.common.collect.X6
    public Map column(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedMap(this.delegate().column(object0), this.mutex);
    }

    @Override  // com.google.common.collect.X6
    public Set columnKeySet() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSet(this.delegate().columnKeySet(), this.mutex);
    }

    @Override  // com.google.common.collect.X6
    public Map columnMap() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedMap(T4.transformValues(this.delegate().columnMap(), new U6(this)), this.mutex);
    }

    @Override  // com.google.common.collect.X6
    public boolean contains(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().contains(object0, object1);
    }

    @Override  // com.google.common.collect.X6
    public boolean containsColumn(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsColumn(object0);
    }

    @Override  // com.google.common.collect.X6
    public boolean containsRow(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsRow(object0);
    }

    @Override  // com.google.common.collect.X6
    public boolean containsValue(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsValue(object0);
    }

    public X6 delegate() {
        return (X6)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedObject
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.X6
    public boolean equals(Object object0) {
        Object object1;
        if(this == object0) {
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

    @Override  // com.google.common.collect.X6
    public Object get(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().get(object0, object1);
    }

    @Override  // com.google.common.collect.X6
    public int hashCode() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().hashCode();
    }

    @Override  // com.google.common.collect.X6
    public boolean isEmpty() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().isEmpty();
    }

    @Override  // com.google.common.collect.X6
    public Object put(Object object0, Object object1, Object object2) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().put(object0, object1, object2);
    }

    @Override  // com.google.common.collect.X6
    public void putAll(X6 x60) {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            this.delegate().putAll(x60);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override  // com.google.common.collect.X6
    public Object remove(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().remove(object0, object1);
    }

    @Override  // com.google.common.collect.X6
    public Map row(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedMap(this.delegate().row(object0), this.mutex);
    }

    @Override  // com.google.common.collect.X6
    public Set rowKeySet() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSet(this.delegate().rowKeySet(), this.mutex);
    }

    @Override  // com.google.common.collect.X6
    public Map rowMap() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedMap(T4.transformValues(this.delegate().rowMap(), new T6(this)), this.mutex);
    }

    @Override  // com.google.common.collect.X6
    public int size() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().size();
    }

    @Override  // com.google.common.collect.X6
    public Collection values() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedCollection(this.delegate().values(), this.mutex, null);
    }
}

