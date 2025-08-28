package com.google.common.cache;

import com.google.common.collect.ImmutableMap;
import java.io.ObjectInputStream;
import java.io.Serializable;

final class LocalCache.LoadingSerializationProxy extends LocalCache.ManualSerializationProxy implements y, Serializable {
    transient y autoDelegate;
    private static final long serialVersionUID = 1L;

    public LocalCache.LoadingSerializationProxy(k0 k00) {
        super(k00);
    }

    @Override  // com.google.common.cache.y
    public final Object apply(Object object0) {
        return this.autoDelegate.apply(object0);
    }

    @Override  // com.google.common.cache.y
    public Object get(Object object0) {
        return this.autoDelegate.get(object0);
    }

    @Override  // com.google.common.cache.y
    public ImmutableMap getAll(Iterable iterable0) {
        return this.autoDelegate.getAll(iterable0);
    }

    @Override  // com.google.common.cache.y
    public Object getUnchecked(Object object0) {
        return this.autoDelegate.getUnchecked(object0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        objectInputStream0.defaultReadObject();
        this.autoDelegate = this.recreateCacheBuilder().build(this.loader);
    }

    private Object readResolve() {
        return this.autoDelegate;
    }

    @Override  // com.google.common.cache.y
    public void refresh(Object object0) {
        this.autoDelegate.refresh(object0);
    }
}

