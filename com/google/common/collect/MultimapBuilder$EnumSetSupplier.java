package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.j0;
import java.io.Serializable;
import java.util.EnumSet;
import java.util.Set;

final class MultimapBuilder.EnumSetSupplier implements E0, Serializable {
    private final Class clazz;

    public MultimapBuilder.EnumSetSupplier(Class class0) {
        super();
        this.clazz = (Class)j0.checkNotNull(class0);
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }

    public Set get() {
        return EnumSet.noneOf(this.clazz);
    }
}

