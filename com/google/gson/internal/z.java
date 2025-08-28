package com.google.gson.internal;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;

public final class z extends AbstractSet {
    public final LinkedTreeMap b;

    public z(LinkedTreeMap linkedTreeMap0) {
        this.b = linkedTreeMap0;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return object0 instanceof Map.Entry && this.b.findByEntry(((Map.Entry)object0)) != null;
    }

    @Override
    public Iterator iterator() {
        return new y(this.b);  // 初始化器: Lcom/google/gson/internal/C;-><init>(Lcom/google/gson/internal/LinkedTreeMap;)V
    }

    @Override
    public boolean remove(Object object0) {
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        LinkedTreeMap linkedTreeMap0 = this.b;
        D d0 = linkedTreeMap0.findByEntry(((Map.Entry)object0));
        if(d0 == null) {
            return false;
        }
        linkedTreeMap0.removeInternal(d0, true);
        return true;
    }

    @Override
    public int size() {
        return this.b.size;
    }
}

