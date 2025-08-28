package com.google.common.cache;

import com.google.common.base.Q;
import com.google.common.base.j0;
import java.io.Serializable;

final class CacheLoader.FunctionToCacheLoader extends v implements Serializable {
    private final Q computingFunction;
    private static final long serialVersionUID;

    public CacheLoader.FunctionToCacheLoader(Q q0) {
        super();
        this.computingFunction = (Q)j0.checkNotNull(q0);
    }

    @Override  // com.google.common.cache.v
    public Object load(Object object0) {
        Object object1 = j0.checkNotNull(object0);
        return this.computingFunction.apply(object1);
    }
}

