package com.google.common.collect;

import java.util.Set;

public final class LinkedHashMultiset extends AbstractMapBasedMultiset {
    public LinkedHashMultiset(int v) {
        super(v);
    }

    @Override  // com.google.common.collect.K
    public boolean contains(Object object0) {
        return super.contains(object0);
    }

    public static LinkedHashMultiset create() {
        return LinkedHashMultiset.create(3);
    }

    public static LinkedHashMultiset create(int v) {
        return new LinkedHashMultiset(v);
    }

    public static LinkedHashMultiset create(Iterable iterable0) {
        LinkedHashMultiset linkedHashMultiset0 = LinkedHashMultiset.create((iterable0 instanceof j5 ? ((j5)iterable0).elementSet().size() : 11));
        D2.addAll(linkedHashMultiset0, iterable0);
        return linkedHashMultiset0;
    }

    @Override  // com.google.common.collect.K
    public Set elementSet() {
        return super.elementSet();
    }

    @Override  // com.google.common.collect.K
    public Set entrySet() {
        return super.entrySet();
    }

    @Override  // com.google.common.collect.K
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override  // com.google.common.collect.AbstractMapBasedMultiset
    public D5 newBackingMap(int v) {
        return new E5(v, 0);  // 初始化器: Lcom/google/common/collect/D5;-><init>(II)V
    }
}

