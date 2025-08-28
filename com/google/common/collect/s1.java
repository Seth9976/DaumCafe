package com.google.common.collect;

import java.util.Comparator;
import java.util.Map.Entry;

public final class S1 extends b2 {
    public S1() {
        super();
    }

    public ImmutableListMultimap build() {
        return (ImmutableListMultimap)super.build();
    }

    @Override  // com.google.common.collect.b2
    public ImmutableMultimap build() {
        return this.build();
    }

    public S1 orderKeysBy(Comparator comparator0) {
        super.orderKeysBy(comparator0);
        return this;
    }

    @Override  // com.google.common.collect.b2
    public b2 orderKeysBy(Comparator comparator0) {
        return this.orderKeysBy(comparator0);
    }

    public S1 orderValuesBy(Comparator comparator0) {
        super.orderValuesBy(comparator0);
        return this;
    }

    @Override  // com.google.common.collect.b2
    public b2 orderValuesBy(Comparator comparator0) {
        return this.orderValuesBy(comparator0);
    }

    public S1 put(Object object0, Object object1) {
        super.put(object0, object1);
        return this;
    }

    public S1 put(Map.Entry map$Entry0) {
        super.put(map$Entry0);
        return this;
    }

    @Override  // com.google.common.collect.b2
    public b2 put(Object object0, Object object1) {
        return this.put(object0, object1);
    }

    @Override  // com.google.common.collect.b2
    public b2 put(Map.Entry map$Entry0) {
        return this.put(map$Entry0);
    }

    public S1 putAll(U4 u40) {
        super.putAll(u40);
        return this;
    }

    public S1 putAll(Iterable iterable0) {
        super.putAll(iterable0);
        return this;
    }

    public S1 putAll(Object object0, Iterable iterable0) {
        super.putAll(object0, iterable0);
        return this;
    }

    public S1 putAll(Object object0, Object[] arr_object) {
        super.putAll(object0, arr_object);
        return this;
    }

    @Override  // com.google.common.collect.b2
    public b2 putAll(U4 u40) {
        return this.putAll(u40);
    }

    @Override  // com.google.common.collect.b2
    public b2 putAll(Iterable iterable0) {
        return this.putAll(iterable0);
    }

    @Override  // com.google.common.collect.b2
    public b2 putAll(Object object0, Iterable iterable0) {
        return this.putAll(object0, iterable0);
    }

    @Override  // com.google.common.collect.b2
    public b2 putAll(Object object0, Object[] arr_object) {
        return this.putAll(object0, arr_object);
    }
}

