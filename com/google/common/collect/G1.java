package com.google.common.collect;

import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.base.m0;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;

public final class g1 extends AbstractCollection {
    public final f1 b;

    public g1(f1 f10) {
        super();
        this.b = (f1)j0.checkNotNull(f10);
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return ((H)this.b).containsValue(object0);
    }

    @Override
    public Iterator iterator() {
        return new S(this.b.entries().iterator(), 1);
    }

    @Override
    public boolean remove(Object object0) {
        k0 k00 = this.b.entryPredicate();
        Iterator iterator0 = this.b.unfiltered().entries().iterator();
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            if(k00.apply(((Map.Entry)object1)) && d0.equal(((Map.Entry)object1).getValue(), object0)) {
                iterator0.remove();
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        return D2.removeIf(this.b.unfiltered().entries(), m0.and(this.b.entryPredicate(), m0.compose(m0.in(collection0), Maps.EntryFunction.VALUE)));
    }

    @Override
    public boolean retainAll(Collection collection0) {
        return D2.removeIf(this.b.unfiltered().entries(), m0.and(this.b.entryPredicate(), m0.compose(m0.not(m0.in(collection0)), Maps.EntryFunction.VALUE)));
    }

    @Override
    public int size() {
        return this.b.size();
    }
}

