package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public class a5 extends K {
    public final H b;

    public a5(H h0) {
        super();
        this.b = h0;
    }

    @Override  // com.google.common.collect.K
    public void clear() {
        this.b.clear();
    }

    @Override  // com.google.common.collect.K
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override  // com.google.common.collect.K
    public int count(Object object0) {
        Collection collection0 = (Collection)T4.h(this.b.asMap(), object0);
        return collection0 == null ? 0 : collection0.size();
    }

    @Override  // com.google.common.collect.K
    public final int distinctElements() {
        return this.b.asMap().size();
    }

    @Override  // com.google.common.collect.K
    public final Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override  // com.google.common.collect.K
    public Set elementSet() {
        return this.b.keySet();
    }

    @Override  // com.google.common.collect.K
    public final Iterator entryIterator() {
        return new S(this.b.asMap().entrySet().iterator(), 2);
    }

    @Override  // com.google.common.collect.j5
    public Iterator iterator() {
        return new c4(this.b.entries().iterator());  // 初始化器: Lcom/google/common/collect/i7;-><init>(Ljava/util/Iterator;)V
    }

    @Override  // com.google.common.collect.K
    public int remove(Object object0, int v) {
        V6.f(v, "occurrences");
        if(v == 0) {
            return this.count(object0);
        }
        Collection collection0 = (Collection)T4.h(this.b.asMap(), object0);
        if(collection0 == null) {
            return 0;
        }
        int v2 = collection0.size();
        if(v >= v2) {
            collection0.clear();
            return v2;
        }
        Iterator iterator0 = collection0.iterator();
        for(int v1 = 0; v1 < v; ++v1) {
            iterator0.next();
            iterator0.remove();
        }
        return v2;
    }

    @Override  // com.google.common.collect.j5
    public int size() {
        return this.b.size();
    }
}

