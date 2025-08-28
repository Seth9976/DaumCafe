package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

class Synchronized.SynchronizedMultiset extends Synchronized.SynchronizedCollection implements j5 {
    transient Set elementSet;
    transient Set entrySet;
    private static final long serialVersionUID;

    public Synchronized.SynchronizedMultiset(j5 j50, Object object0) {
        super(j50, object0, null);
    }

    @Override  // com.google.common.collect.j5
    public int add(Object object0, int v) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().add(object0, v);
    }

    @Override  // com.google.common.collect.j5
    public int count(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().count(object0);
    }

    public j5 delegate() {
        return (j5)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Collection delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.j5
    public Set elementSet() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.elementSet == null) {
                this.elementSet = V6.b(this.delegate().elementSet(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.elementSet;
    }

    @Override  // com.google.common.collect.j5
    public Set entrySet() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.entrySet == null) {
                this.entrySet = V6.b(this.delegate().entrySet(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.entrySet;
    }

    @Override  // com.google.common.collect.j5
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

    @Override  // com.google.common.collect.j5
    public int hashCode() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().hashCode();
    }

    @Override  // com.google.common.collect.j5
    public int remove(Object object0, int v) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().remove(object0, v);
    }

    @Override  // com.google.common.collect.j5
    public int setCount(Object object0, int v) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().setCount(object0, v);
    }

    @Override  // com.google.common.collect.j5
    public boolean setCount(Object object0, int v, int v1) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().setCount(object0, v, v1);
    }
}

