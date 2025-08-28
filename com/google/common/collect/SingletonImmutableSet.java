package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Iterator;

final class SingletonImmutableSet extends ImmutableSet {
    final transient Object element;

    public SingletonImmutableSet(Object object0) {
        super();
        this.element = j0.checkNotNull(object0);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public ImmutableList asList() {
        return ImmutableList.of(this.element);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return this.element.equals(object0);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] arr_object, int v) {
        arr_object[v] = this.element;
        return v + 1;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public final int hashCode() {
        return this.element.hashCode();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public x7 iterator() {
        return S2.singletonIterator(this.element);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public String toString() {
        return '[' + this.element.toString() + ']';
    }
}

