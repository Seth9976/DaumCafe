package com.google.common.collect;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

class Multimaps.UnmodifiableListMultimap extends Multimaps.UnmodifiableMultimap implements h3 {
    private static final long serialVersionUID;

    public Multimaps.UnmodifiableListMultimap(h3 h30) {
        super(h30);
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap
    public U4 delegate() {
        return this.delegate();
    }

    public h3 delegate() {
        return (h3)super.delegate();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.h3
    public Collection get(Object object0) {
        return this.get(object0);
    }

    @Override  // com.google.common.collect.h3
    public List get(Object object0) {
        return Collections.unmodifiableList(this.delegate().get(object0));
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.h3
    public Collection removeAll(Object object0) {
        return this.removeAll(object0);
    }

    @Override  // com.google.common.collect.h3
    public List removeAll(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.Multimaps$UnmodifiableMultimap, com.google.common.collect.h3
    public Collection replaceValues(Object object0, Iterable iterable0) {
        return this.replaceValues(object0, iterable0);
    }

    @Override  // com.google.common.collect.h3
    public List replaceValues(Object object0, Iterable iterable0) {
        throw new UnsupportedOperationException();
    }
}

