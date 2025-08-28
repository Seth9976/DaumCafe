package com.google.common.collect;

import com.google.common.base.E0;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

class StandardRowSortedTable extends StandardTable implements T5 {
    private static final long serialVersionUID;

    public StandardRowSortedTable(SortedMap sortedMap0, E0 e00) {
        super(sortedMap0, e00);
    }

    @Override  // com.google.common.collect.StandardTable
    public Map createRowMap() {
        return this.createRowMap();
    }

    public SortedMap createRowMap() {
        return new x6(this);
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Set rowKeySet() {
        return this.rowKeySet();
    }

    @Override  // com.google.common.collect.T5
    public SortedSet rowKeySet() {
        return (SortedSet)this.rowMap().keySet();
    }

    @Override  // com.google.common.collect.StandardTable, com.google.common.collect.T5
    public Map rowMap() {
        return this.rowMap();
    }

    @Override  // com.google.common.collect.T5
    public SortedMap rowMap() {
        return (SortedMap)super.rowMap();
    }

    private SortedMap sortedBackingMap() {
        return (SortedMap)this.backingMap;
    }
}

