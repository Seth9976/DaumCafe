package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

class Synchronized.SynchronizedAsMapEntries extends Synchronized.SynchronizedSet {
    private static final long serialVersionUID;

    public Synchronized.SynchronizedAsMapEntries(Set set0, Object object0) {
        super(set0, object0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public boolean contains(Object object0) {
        boolean z;
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            Set set0 = this.delegate();
            if(object0 instanceof Map.Entry) {
                j0.checkNotNull(((Map.Entry)object0));
                z = set0.contains(new g4(((Map.Entry)object0)));
            }
            else {
                z = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        return z;
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public boolean containsAll(Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return n0.b(this.delegate(), collection0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedSet
    public boolean equals(Object object0) {
        Object object1;
        if(object0 == this) {
            return true;
        }
        try {
            object1 = this.mutex;
            return m6.a(this.delegate(), object0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Iterator iterator() {
        return new S6(this, super.iterator(), 0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public boolean remove(Object object0) {
        boolean z;
        Object object1 = this.mutex;
        __monitor_enter(object1);
        try {
            Set set0 = this.delegate();
            if(object0 instanceof Map.Entry) {
                j0.checkNotNull(((Map.Entry)object0));
                z = set0.remove(new g4(((Map.Entry)object0)));
            }
            else {
                z = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object1);
            throw throwable0;
        }
        __monitor_exit(object1);
        return z;
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public boolean removeAll(Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return S2.removeAll(this.delegate().iterator(), collection0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public boolean retainAll(Collection collection0) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return S2.retainAll(this.delegate().iterator(), collection0);
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Object[] toArray() {
        Object[] arr_object;
        Object object0 = this.mutex;
        __monitor_enter(object0);
        try {
            Set set0 = this.delegate();
            arr_object = new Object[set0.size()];
            B5.b(set0, arr_object);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return arr_object;
    }

    @Override  // com.google.common.collect.Synchronized$SynchronizedCollection
    public Object[] toArray(Object[] arr_object) {
        __monitor_enter(this.mutex);
        __monitor_exit(this.mutex);
        return B5.c(this.delegate(), arr_object);
    }
}

