package com.google.common.collect;

import java.util.List;

class Sets.CartesianSet.1 extends ImmutableList {
    final ImmutableList val$axes;

    public Sets.CartesianSet.1(ImmutableList immutableList0) {
        this.val$axes = immutableList0;
        super();
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public List get(int v) {
        return ((ImmutableSet)this.val$axes.get(v)).asList();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return true;
    }

    @Override
    public int size() {
        return this.val$axes.size();
    }
}

