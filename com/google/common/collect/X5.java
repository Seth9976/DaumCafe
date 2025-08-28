package com.google.common.collect;

import java.util.Iterator;

public abstract class x5 extends K {
    @Override  // com.google.common.collect.K
    public void clear() {
        this.elementSet().clear();
    }

    @Override  // com.google.common.collect.K
    public abstract int count(Object arg1);

    @Override  // com.google.common.collect.K
    public int distinctElements() {
        return this.elementSet().size();
    }

    @Override  // com.google.common.collect.j5
    public Iterator iterator() {
        return y5.c(this);
    }

    @Override  // com.google.common.collect.j5
    public int size() {
        return y5.d(this);
    }
}

