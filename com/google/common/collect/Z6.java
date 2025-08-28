package com.google.common.collect;

import com.google.common.base.k0;
import com.google.common.base.m0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public final class z6 extends h6 {
    public final D6 b;

    public z6(D6 d60) {
        this.b = d60;
        super();
    }

    @Override
    public void clear() {
        k0 k00 = m0.alwaysTrue();
        this.b.b(k00);
    }

    @Override
    public boolean contains(Object object0) {
        if(object0 instanceof Map.Entry) {
            Object object1 = ((Map.Entry)object0).getKey();
            Object object2 = ((Map.Entry)object0).getValue();
            return this.b.f.containsMapping(object1, this.b.e, object2);
        }
        return false;
    }

    @Override
    public boolean isEmpty() {
        return !this.b.f.containsColumn(this.b.e);
    }

    @Override
    public Iterator iterator() {
        return new j0(this.b);
    }

    @Override
    public boolean remove(Object object0) {
        if(object0 instanceof Map.Entry) {
            Object object1 = ((Map.Entry)object0).getKey();
            Object object2 = ((Map.Entry)object0).getValue();
            return this.b.f.removeMapping(object1, this.b.e, object2);
        }
        return false;
    }

    @Override  // com.google.common.collect.h6
    public boolean retainAll(Collection collection0) {
        k0 k00 = m0.not(m0.in(collection0));
        return this.b.b(k00);
    }

    @Override
    public int size() {
        D6 d60 = this.b;
        int v = 0;
        for(Object object0: d60.f.backingMap.values()) {
            if(((Map)object0).containsKey(d60.e)) {
                ++v;
            }
        }
        return v;
    }
}

