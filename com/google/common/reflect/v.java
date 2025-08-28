package com.google.common.reflect;

import com.google.common.collect.H5;
import java.util.HashMap;
import java.util.Objects;

public final class v extends H5 {
    public final H5 b;
    public final HashMap c;

    public v(H5 h50, HashMap hashMap0) {
        this.b = h50;
        this.c = hashMap0;
        super();
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        Object object2 = this.c.get(object0);
        Objects.requireNonNull(object2);
        Object object3 = this.c.get(object1);
        Objects.requireNonNull(object3);
        return this.b.compare(object2, object3);
    }
}

