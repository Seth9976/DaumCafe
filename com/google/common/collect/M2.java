package com.google.common.collect;

import java.util.Comparator;
import java.util.Map.Entry;
import java.util.Objects;

public final class m2 implements Comparator {
    public final Comparator b;

    public m2(Comparator comparator0) {
        super();
        this.b = comparator0;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((Map.Entry)object0), ((Map.Entry)object1));
    }

    public int compare(Map.Entry map$Entry0, Map.Entry map$Entry1) {
        Objects.requireNonNull(map$Entry0);
        Objects.requireNonNull(map$Entry1);
        Object object0 = map$Entry0.getKey();
        Object object1 = map$Entry1.getKey();
        return this.b.compare(object0, object1);
    }
}

