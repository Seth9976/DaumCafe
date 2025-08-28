package com.google.common.collect;

import com.google.common.base.E0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

final class MultimapBuilder.ArrayListSupplier implements E0, Serializable {
    private final int expectedValuesPerKey;

    public MultimapBuilder.ArrayListSupplier(int v) {
        super();
        V6.f(v, "expectedValuesPerKey");
        this.expectedValuesPerKey = v;
    }

    @Override  // com.google.common.base.E0
    public Object get() {
        return this.get();
    }

    public List get() {
        return new ArrayList(this.expectedValuesPerKey);
    }
}

