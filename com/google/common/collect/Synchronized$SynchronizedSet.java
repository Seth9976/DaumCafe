package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

class Synchronized.SynchronizedSet extends Synchronized.SynchronizedCollection implements Set {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedSet(Set set0, Object object0) {
        super(set0, object0, null);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Collection delegate() {
        return this.delegate();
    }

    public Set delegate() {
        return (Set)super.delegate();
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
    public int hashCode() {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return this.delegate().hashCode();
    }
}

