package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

public class g6 extends f6 implements SortedSet {
    @Override
    public Comparator comparator() {
        return ((SortedSet)this.b).comparator();
    }

    @Override
    public Object first() {
        return S2.find(this.b.iterator(), this.c);
    }

    @Override
    public SortedSet headSet(Object object0) {
        return new g6(((SortedSet)this.b).headSet(object0), this.c);  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
    }

    @Override
    public Object last() {
        Object object0;
        for(SortedSet sortedSet0 = (SortedSet)this.b; true; sortedSet0 = sortedSet0.headSet(object0)) {
            object0 = sortedSet0.last();
            if(this.c.apply(object0)) {
                break;
            }
        }
        return object0;
    }

    @Override
    public SortedSet subSet(Object object0, Object object1) {
        return new g6(((SortedSet)this.b).subSet(object0, object1), this.c);  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
    }

    @Override
    public SortedSet tailSet(Object object0) {
        return new g6(((SortedSet)this.b).tailSet(object0), this.c);  // 初始化器: Lcom/google/common/collect/h0;-><init>(Ljava/util/Collection;Lcom/google/common/base/k0;)V
    }
}

