package com.kakao.adfit.k;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

abstract class i implements Serializable, Collection {
    private final Collection a;
    final Object b;

    public i(Collection collection0) {
        super();
        if(collection0 == null) {
            throw new NullPointerException("Collection must not be null.");
        }
        this.a = collection0;
        this.b = this;
    }

    public Collection a() {
        return this.a;
    }

    @Override
    public boolean add(Object object0) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().add(object0);
    }

    @Override
    public boolean addAll(Collection collection0) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().addAll(collection0);
    }

    @Override
    public void clear() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.a().clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override
    public boolean contains(Object object0) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().containsAll(collection0);
    }

    @Override
    public boolean isEmpty() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.a().iterator();
    }

    @Override
    public boolean remove(Object object0) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().remove(object0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().removeAll(collection0);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().retainAll(collection0);
    }

    @Override
    public int size() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().size();
    }

    @Override
    public Object[] toArray() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().toArray(arr_object);
    }

    @Override
    public String toString() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.a().toString();
    }
}

