package com.google.common.collect;

import com.google.common.base.E0;
import java.io.Serializable;
import java.util.Set;

final class MultimapBuilder.LinkedHashSetSupplier implements E0, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder.LinkedHashSetSupplier(int v) {
        super();
        V6.f(v, "expectedValuesPerKey");
        this.expectedValuesPerKey = v;
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }

    public Set get() {
        return CompactLinkedHashSet.createWithExpectedSize(this.expectedValuesPerKey);
    }
}

