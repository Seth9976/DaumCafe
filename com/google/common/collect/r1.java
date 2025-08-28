package com.google.common.collect;

import java.util.Iterator;

public final class R1 extends N1 {
    public R1() {
        super(4);
    }

    @Override  // com.google.common.collect.N1
    public N1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.N1
    public O1 add(Object object0) {
        return this.add(object0);
    }

    @Override  // com.google.common.collect.N1
    public O1 add(Object[] arr_object) {
        return this.add(arr_object);
    }

    public R1 add(Object object0) {
        super.add(object0);
        return this;
    }

    public R1 add(Object[] arr_object) {
        super.add(arr_object);
        return this;
    }

    @Override  // com.google.common.collect.N1
    public O1 addAll(Iterable iterable0) {
        return this.addAll(iterable0);
    }

    @Override  // com.google.common.collect.O1
    public O1 addAll(Iterator iterator0) {
        return this.addAll(iterator0);
    }

    public R1 addAll(Iterable iterable0) {
        super.addAll(iterable0);
        return this;
    }

    public R1 addAll(Iterator iterator0) {
        super.addAll(iterator0);
        return this;
    }

    @Override  // com.google.common.collect.O1
    public ImmutableCollection build() {
        return this.build();
    }

    public ImmutableList build() {
        this.c = true;
        return ImmutableList.asImmutableList(this.a, this.b);
    }
}

