package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

class Synchronized.SynchronizedMap extends Synchronized.SynchronizedObject implements Map {
    transient Set entrySet;
    transient Set keySet;
    private static final long serialVersionUID;
    transient Collection values;

    public Synchronized.SynchronizedMap(Map map0, Object object0) {
        super(map0, object0);
    }

    @Override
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

    @Override
    public boolean containsKey(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsKey(object0);
    }

    @Override
    public boolean containsValue(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().containsValue(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedObject
    public Object delegate() {
        return this.delegate();
    }

    public Map delegate() {
        return (Map)super.delegate();
    }

    @Override
    public Set entrySet() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.entrySet == null) {
                this.entrySet = new Synchronized.SynchronizedSet(this.delegate().entrySet(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.entrySet;
    }

    @Override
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

    @Override
    public Object get(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().get(object0);
    }

    @Override
    public int hashCode() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().hashCode();
    }

    @Override
    public boolean isEmpty() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().isEmpty();
    }

    @Override
    public Set keySet() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.keySet == null) {
                this.keySet = new Synchronized.SynchronizedSet(this.delegate().keySet(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.keySet;
    }

    @Override
    public Object put(Object object0, Object object1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().put(object0, object1);
    }

    @Override
    public void putAll(Map map0) {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            this.delegate().putAll(map0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override
    public Object remove(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().remove(object0);
    }

    @Override
    public int size() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().size();
    }

    @Override
    public Collection values() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.values == null) {
                this.values = new Synchronized.SynchronizedCollection(this.delegate().values(), this.mutex, null);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.values;
    }
}

