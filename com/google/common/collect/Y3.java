package com.google.common.collect;

import java.util.Iterator;
import java.util.Map.Entry;

public final class y3 extends E3 {
    public final MapMakerInternalMap b;

    public y3(MapMakerInternalMap mapMakerInternalMap0) {
        this.b = mapMakerInternalMap0;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        Object object1 = ((Map.Entry)object0).getKey();
        if(object1 == null) {
            return false;
        }
        Object object2 = this.b.get(object1);
        return object2 != null && this.b.valueEquivalence().equivalent(((Map.Entry)object0).getValue(), object2);
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return new x3(this.b);  // 初始化器: Lcom/google/common/collect/z3;-><init>(Lcom/google/common/collect/MapMakerInternalMap;)V
    }

    @Override
    public boolean remove(Object object0) {
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        Object object1 = ((Map.Entry)object0).getKey();
        if(object1 != null) {
            Object object2 = ((Map.Entry)object0).getValue();
            return this.b.remove(object1, object2);
        }
        return false;
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

