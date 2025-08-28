package com.google.common.cache;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.Serializable;

final class CacheLoader.SupplierToCacheLoader extends v implements Serializable {
    private final E0 computingSupplier;
    private static final long serialVersionUID;

    public CacheLoader.SupplierToCacheLoader(E0 e00) {
        super();
        this.computingSupplier = (E0)j0.checkNotNull(e00);
    }

    @Override  // com.google.common.cache.v
    public Object load(Object object0) {
        j0.checkNotNull(object0);
        return this.computingSupplier.get();
    }
}

