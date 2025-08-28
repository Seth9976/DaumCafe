package com.google.common.collect;

public final class i extends m {
    public final int g;

    public i(AbstractMapBasedMultimap abstractMapBasedMultimap0, int v) {
        this.g = v;
        super(abstractMapBasedMultimap0);
    }

    @Override  // com.google.common.collect.m
    public final Object a(Object object0, Object object1) {
        return this.g != 0 ? T4.immutableEntry(object0, object1) : object1;
    }
}

