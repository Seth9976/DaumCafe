package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

public final class x6 extends O6 implements SortedMap {
    public final StandardRowSortedTable f;

    public x6(StandardRowSortedTable standardRowSortedTable0) {
        this.f = standardRowSortedTable0;
        super(standardRowSortedTable0);
    }

    @Override
    public Comparator comparator() {
        return this.f.sortedBackingMap().comparator();
    }

    @Override  // com.google.common.collect.S4
    public final Set createKeySet() {
        return new J4(this);  // 初始化器: Lcom/google/common/collect/E4;-><init>(Ljava/util/Map;)V
    }

    @Override
    public Object firstKey() {
        return this.f.sortedBackingMap().firstKey();
    }

    @Override
    public SortedMap headMap(Object object0) {
        j0.checkNotNull(object0);
        return new StandardRowSortedTable(this.f.sortedBackingMap().headMap(object0), this.f.factory).rowMap();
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
        return this.f.sortedBackingMap().lastKey();
    }

    @Override
    public SortedMap subMap(Object object0, Object object1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        return new StandardRowSortedTable(this.f.sortedBackingMap().subMap(object0, object1), this.f.factory).rowMap();
    }

    @Override
    public SortedMap tailMap(Object object0) {
        j0.checkNotNull(object0);
        return new StandardRowSortedTable(this.f.sortedBackingMap().tailMap(object0), this.f.factory).rowMap();
    }
}

