package com.google.common.collect;

import com.google.common.base.d0;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;

public final class p0 extends AbstractSet {
    public final CompactHashMap b;

    public p0(CompactHashMap compactHashMap0) {
        this.b = compactHashMap0;
        super();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        CompactHashMap compactHashMap0 = this.b;
        Map map0 = compactHashMap0.delegateOrNull();
        if(map0 != null) {
            return map0.entrySet().contains(object0);
        }
        if(object0 instanceof Map.Entry) {
            int v = compactHashMap0.indexOf(((Map.Entry)object0).getKey());
            return v != -1 && d0.equal(compactHashMap0.value(v), ((Map.Entry)object0).getValue());
        }
        return false;
    }

    @Override
    public Iterator iterator() {
        return this.b.entrySetIterator();
    }

    @Override
    public boolean remove(Object object0) {
        CompactHashMap compactHashMap0 = this.b;
        Map map0 = compactHashMap0.delegateOrNull();
        if(map0 != null) {
            return map0.entrySet().remove(object0);
        }
        if(!(object0 instanceof Map.Entry) || compactHashMap0.needsAllocArrays()) {
            return false;
        }
        int v = compactHashMap0.hashTableMask();
        int v1 = V6.s(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue(), v, compactHashMap0.requireTable(), compactHashMap0.requireEntries(), compactHashMap0.requireKeys(), compactHashMap0.requireValues());
        if(v1 == -1) {
            return false;
        }
        compactHashMap0.moveLastEntry(v1, v);
        CompactHashMap.access$1210(compactHashMap0);
        compactHashMap0.incrementModCount();
        return true;
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

