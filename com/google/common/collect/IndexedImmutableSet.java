package com.google.common.collect;

import java.util.Iterator;

abstract class IndexedImmutableSet extends ImmutableSet {
    public IndexedImmutableSet() {
        super();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] arr_object, int v) {
        return this.asList().copyIntoArray(arr_object, v);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public ImmutableList createAsList() {
        return new ImmutableList() {
            {
                IndexedImmutableSet.this = indexedImmutableSet0;
                super();
            }

            @Override
            public Object get(int v) {
                return IndexedImmutableSet.this.get(v);
            }

            @Override  // com.google.common.collect.ImmutableCollection
            public boolean isPartialView() {
                return IndexedImmutableSet.this.isPartialView();
            }

            @Override
            public int size() {
                return IndexedImmutableSet.this.size();
            }
        };
    }

    public abstract Object get(int arg1);

    @Override  // com.google.common.collect.ImmutableSet
    public x7 iterator() {
        return this.asList().iterator();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Iterator iterator() {
        return this.iterator();
    }
}

