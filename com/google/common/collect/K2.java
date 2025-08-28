package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map.Entry;
import java.util.Set;

public final class k2 extends b2 {
    public k2() {
        super();
    }

    @Override  // com.google.common.collect.b2
    public final Collection a() {
        return CompactHashSet.create();
    }

    @Override  // com.google.common.collect.b2
    public ImmutableMultimap build() {
        return this.build();
    }

    public ImmutableSetMultimap build() {
        Set set0 = this.a.entrySet();
        Comparator comparator0 = this.b;
        if(comparator0 != null) {
            set0 = H5.from(comparator0).onKeys().immutableSortedCopy(set0);
        }
        return ImmutableSetMultimap.fromMapEntries(set0, this.c);
    }

    @Override  // com.google.common.collect.b2
    public b2 orderKeysBy(Comparator comparator0) {
        return this.orderKeysBy(comparator0);
    }

    public k2 orderKeysBy(Comparator comparator0) {
        super.orderKeysBy(comparator0);
        return this;
    }

    @Override  // com.google.common.collect.b2
    public b2 orderValuesBy(Comparator comparator0) {
        return this.orderValuesBy(comparator0);
    }

    public k2 orderValuesBy(Comparator comparator0) {
        super.orderValuesBy(comparator0);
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

    public k2 put(Object object0, Object object1) {
        super.put(object0, object1);
        return this;
    }

    public k2 put(Map.Entry map$Entry0) {
        super.put(map$Entry0);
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

    public k2 putAll(U4 u40) {
        for(Object object0: u40.asMap().entrySet()) {
            this.putAll(((Map.Entry)object0).getKey(), ((Iterable)((Map.Entry)object0).getValue()));
        }
        return this;
    }

    public k2 putAll(Iterable iterable0) {
        super.putAll(iterable0);
        return this;
    }

    public k2 putAll(Object object0, Iterable iterable0) {
        super.putAll(object0, iterable0);
        return this;
    }

    public k2 putAll(Object object0, Object[] arr_object) {
        return this.putAll(object0, Arrays.asList(arr_object));
    }
}

