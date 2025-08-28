package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

class Synchronized.SynchronizedSetMultimap extends Synchronized.SynchronizedMultimap implements U5 {
    transient Set entrySet;
    private static final long serialVersionUID;

    public Synchronized.SynchronizedSetMultimap(U5 u50, Object object0) {
        super(u50, object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap
    public U4 delegate() {
        return this.delegate();
    }

    public U5 delegate() {
        return (U5)super.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.U5
    public Collection entries() {
        return this.entries();
    }

    @Override  // com.google.common.collect.U5
    public Set entries() {
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            if(this.entrySet == null) {
                this.entrySet = new Synchronized.SynchronizedSet(this.delegate().entries(), this.mutex);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return this.entrySet;
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.U5
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set get(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return new Synchronized.SynchronizedSet(this.delegate().get(object0), this.mutex);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.U5
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.U5
    public Set removeAll(Object object0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().removeAll(object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedMultimap, com.google.common.collect.U5
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.U5
    public Set replaceValues(Object object0, Iterable iterable0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().replaceValues(object0, iterable0);
    }
}

