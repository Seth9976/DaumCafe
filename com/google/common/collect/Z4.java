package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

public final class z4 extends v4 implements SortedMap {
    @Override
    public Comparator comparator() {
        return ((SortedMap)this.e).comparator();
    }

    @Override  // com.google.common.collect.v4
    public final Set createKeySet() {
        return new y4(this);
    }

    @Override
    public Object firstKey() {
        return this.keySet().iterator().next();
    }

    @Override
    public SortedMap headMap(Object object0) {
        return new z4(((SortedMap)this.e).headMap(object0), this.f);  // 初始化器: Lcom/google/common/collect/v4;-><init>(Ljava/util/Map;Lcom/google/common/base/k0;)V
    }

    @Override  // com.google.common.collect.S4
    public Set keySet() {
        return this.keySet();
    }

    public SortedSet keySet() {
        return (SortedSet)super.keySet();
    }

    @Override
    public Object lastKey() {
        Object object0;
        Map map0 = this.e;
        for(SortedMap sortedMap0 = (SortedMap)map0; true; sortedMap0 = ((SortedMap)map0).headMap(object0)) {
            object0 = sortedMap0.lastKey();
            if(this.b(object0, map0.get(object0))) {
                break;
            }
        }
        return object0;
    }

    @Override
    public SortedMap subMap(Object object0, Object object1) {
        return new z4(((SortedMap)this.e).subMap(object0, object1), this.f);  // 初始化器: Lcom/google/common/collect/v4;-><init>(Ljava/util/Map;Lcom/google/common/base/k0;)V
    }

    @Override
    public SortedMap tailMap(Object object0) {
        return new z4(((SortedMap)this.e).tailMap(object0), this.f);  // 初始化器: Lcom/google/common/collect/v4;-><init>(Ljava/util/Map;Lcom/google/common/base/k0;)V
    }
}

