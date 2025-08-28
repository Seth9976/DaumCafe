package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;

public final class v6 extends u6 implements NavigableSet {
    @Override
    public Object ceiling(Object object0) {
        return V6.a(this.b.tailMultiset(object0, BoundType.CLOSED).firstEntry());
    }

    @Override
    public Iterator descendingIterator() {
        return this.descendingSet().iterator();
    }

    @Override
    public NavigableSet descendingSet() {
        return new v6(this.b.descendingMultiset());  // 初始化器: Lcom/google/common/collect/u6;-><init>(Lcom/google/common/collect/s6;)V
    }

    @Override
    public Object floor(Object object0) {
        return V6.a(this.b.headMultiset(object0, BoundType.CLOSED).lastEntry());
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        BoundType boundType0 = BoundType.forBoolean(z);
        return new v6(this.b.headMultiset(object0, boundType0));  // 初始化器: Lcom/google/common/collect/u6;-><init>(Lcom/google/common/collect/s6;)V
    }

    @Override
    public Object higher(Object object0) {
        return V6.a(this.b.tailMultiset(object0, BoundType.OPEN).firstEntry());
    }

    @Override
    public Object lower(Object object0) {
        return V6.a(this.b.headMultiset(object0, BoundType.OPEN).lastEntry());
    }

    @Override
    public Object pollFirst() {
        return V6.a(this.b.pollFirstEntry());
    }

    @Override
    public Object pollLast() {
        return V6.a(this.b.pollLastEntry());
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        BoundType boundType0 = BoundType.forBoolean(z);
        BoundType boundType1 = BoundType.forBoolean(z1);
        return new v6(this.b.subMultiset(object0, boundType0, object1, boundType1));  // 初始化器: Lcom/google/common/collect/u6;-><init>(Lcom/google/common/collect/s6;)V
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        BoundType boundType0 = BoundType.forBoolean(z);
        return new v6(this.b.tailMultiset(object0, boundType0));  // 初始化器: Lcom/google/common/collect/u6;-><init>(Lcom/google/common/collect/s6;)V
    }
}

