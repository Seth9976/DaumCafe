package com.bumptech.glide;

import O2.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class k {
    public final Map a;

    public k(a a0) {
        super();
        this.a = Collections.unmodifiableMap(new HashMap(((HashMap)a0.a)));
    }

    public boolean isEnabled(Class class0) {
        return this.a.containsKey(class0);
    }
}

