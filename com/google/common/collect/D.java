package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class d extends y1 {
    public final AbstractBiMap b;

    public d(AbstractBiMap abstractBiMap0) {
        this.b = abstractBiMap0;
        super();
    }

    @Override  // com.google.common.collect.n1
    public void clear() {
        this.b.clear();
    }

    @Override  // com.google.common.collect.y1
    public final Set delegate() {
        return this.b.delegate.keySet();
    }

    @Override  // com.google.common.collect.n1
    public Iterator iterator() {
        return new c4(this.b.entrySet().iterator());  // 初始化器: Lcom/google/common/collect/i7;-><init>(Ljava/util/Iterator;)V
    }

    @Override  // com.google.common.collect.n1
    public boolean remove(Object object0) {
        if(!this.contains(object0)) {
            return false;
        }
        this.b.removeFromBothMaps(object0);
        return true;
    }

    @Override  // com.google.common.collect.n1
    public boolean removeAll(Collection collection0) {
        return this.standardRemoveAll(collection0);
    }

    @Override  // com.google.common.collect.n1
    public boolean retainAll(Collection collection0) {
        return this.standardRetainAll(collection0);
    }
}

