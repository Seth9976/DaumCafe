package com.google.common.cache;

import java.util.AbstractCollection;
import java.util.Iterator;

public final class Y extends AbstractCollection {
    public final k0 b;

    public Y(k0 k00) {
        this.b = k00;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsValue(object0);
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return new W(this.b);  // 初始化器: Lcom/google/common/cache/I;-><init>(Lcom/google/common/cache/k0;)V
    }

    @Override
    public int size() {
        return this.b.size();
    }

    @Override
    public Object[] toArray() {
        return k0.a(this).toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return k0.a(this).toArray(arr_object);
    }
}

