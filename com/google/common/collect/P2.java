package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Comparator;
import java.util.Iterator;

public final class p2 extends j2 {
    public final Comparator f;

    public p2(Comparator comparator0) {
        super();
        this.f = (Comparator)j0.checkNotNull(comparator0);
    }

    @Override  // com.google.common.collect.j2
    public N1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.j2
    public O1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.j2
    public O1 add(Object[] arr_object) {
        return this.add(arr_object);
    }

    @Override  // com.google.common.collect.j2
    public j2 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.j2
    public j2 add(Object[] arr_object) {
        return this.add(arr_object);
    }

    public p2 add(Object object0) {
        super.add(object0);
        return this;
    }

    public p2 add(Object[] arr_object) {
        super.add(arr_object);
        return this;
    }

    @Override  // com.google.common.collect.j2
    public O1 addAll(Iterable iterable0) {
        return this.addAll(iterable0);
    }

    @Override  // com.google.common.collect.j2
    public O1 addAll(Iterator iterator0) {
        return this.addAll(iterator0);
    }

    @Override  // com.google.common.collect.j2
    public j2 addAll(Iterable iterable0) {
        return this.addAll(iterable0);
    }

    @Override  // com.google.common.collect.j2
    public j2 addAll(Iterator iterator0) {
        return this.addAll(iterator0);
    }

    public p2 addAll(Iterable iterable0) {
        super.addAll(iterable0);
        return this;
    }

    public p2 addAll(Iterator iterator0) {
        super.addAll(iterator0);
        return this;
    }

    @Override  // com.google.common.collect.j2
    public ImmutableCollection build() {
        return this.build();
    }

    @Override  // com.google.common.collect.j2
    public ImmutableSet build() {
        return this.build();
    }

    public ImmutableSortedSet build() {
        ImmutableSortedSet immutableSortedSet0 = ImmutableSortedSet.construct(this.f, this.b, this.a);
        this.b = immutableSortedSet0.size();
        this.c = true;
        return immutableSortedSet0;
    }
}

