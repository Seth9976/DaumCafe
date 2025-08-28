package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

public final class c extends y1 {
    public final Set b;
    public final AbstractBiMap c;

    public c(AbstractBiMap abstractBiMap0) {
        this.c = abstractBiMap0;
        super();
        this.b = abstractBiMap0.delegate.entrySet();
    }

    @Override  // com.google.common.collect.n1
    public void clear() {
        this.c.clear();
    }

    @Override  // com.google.common.collect.n1
    public boolean contains(Object object0) {
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        j0.checkNotNull(((Map.Entry)object0));
        g4 g40 = new g4(((Map.Entry)object0));
        return this.b.contains(g40);
    }

    @Override  // com.google.common.collect.n1
    public boolean containsAll(Collection collection0) {
        return this.standardContainsAll(collection0);
    }

    @Override  // com.google.common.collect.y1
    public final Object delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.y1
    public final Collection delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.y1
    public final Set delegate() {
        return this.b;
    }

    @Override  // com.google.common.collect.n1
    public Iterator iterator() {
        return this.c.entrySetIterator();
    }

    @Override  // com.google.common.collect.n1
    public boolean remove(Object object0) {
        Set set0 = this.b;
        if(set0.contains(object0) && object0 instanceof Map.Entry) {
            this.c.inverse.delegate.remove(((Map.Entry)object0).getValue());
            set0.remove(((Map.Entry)object0));
            return true;
        }
        return false;
    }

    @Override  // com.google.common.collect.n1
    public boolean removeAll(Collection collection0) {
        return this.standardRemoveAll(collection0);
    }

    @Override  // com.google.common.collect.n1
    public boolean retainAll(Collection collection0) {
        return this.standardRetainAll(collection0);
    }

    @Override  // com.google.common.collect.n1
    public Object[] toArray() {
        return this.standardToArray();
    }

    @Override  // com.google.common.collect.n1
    public Object[] toArray(Object[] arr_object) {
        return this.standardToArray(arr_object);
    }
}

