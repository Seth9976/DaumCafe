package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

public class J4 extends E4 implements SortedSet {
    @Override  // com.google.common.collect.E4
    public Map a() {
        return this.b();
    }

    public SortedMap b() {
        return (SortedMap)this.b;
    }

    @Override
    public Comparator comparator() {
        return this.b().comparator();
    }

    @Override
    public Object first() {
        return this.b().firstKey();
    }

    @Override
    public SortedSet headSet(Object object0) {
        return new J4(this.b().headMap(object0));  // 初始化器: Lcom/google/common/collect/E4;-><init>(Ljava/util/Map;)V
    }

    @Override
    public Object last() {
        return this.b().lastKey();
    }

    @Override
    public SortedSet subSet(Object object0, Object object1) {
        return new J4(this.b().subMap(object0, object1));  // 初始化器: Lcom/google/common/collect/E4;-><init>(Ljava/util/Map;)V
    }

    @Override
    public SortedSet tailSet(Object object0) {
        return new J4(this.b().tailMap(object0));  // 初始化器: Lcom/google/common/collect/E4;-><init>(Ljava/util/Map;)V
    }
}

