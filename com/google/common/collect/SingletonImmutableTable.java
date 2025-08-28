package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

class SingletonImmutableTable extends ImmutableTable {
    final Object singleColumnKey;
    final Object singleRowKey;
    final Object singleValue;

    public SingletonImmutableTable(W6 w60) {
        this(w60.getRowKey(), w60.getColumnKey(), w60.getValue());
    }

    public SingletonImmutableTable(Object object0, Object object1, Object object2) {
        super();
        this.singleRowKey = j0.checkNotNull(object0);
        this.singleColumnKey = j0.checkNotNull(object1);
        this.singleValue = j0.checkNotNull(object2);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public ImmutableMap column(Object object0) {
        j0.checkNotNull(object0);
        return this.containsColumn(object0) ? ImmutableMap.of(this.singleRowKey, this.singleValue) : ImmutableMap.of();
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Map column(Object object0) {
        return this.column(object0);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public ImmutableMap columnMap() {
        ImmutableMap immutableMap0 = ImmutableMap.of(this.singleRowKey, this.singleValue);
        return ImmutableMap.of(this.singleColumnKey, immutableMap0);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Map columnMap() {
        return this.columnMap();
    }

    @Override  // com.google.common.collect.ImmutableTable
    public ImmutableSet createCellSet() {
        return ImmutableSet.of(ImmutableTable.cellOf(this.singleRowKey, this.singleColumnKey, this.singleValue));
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Set createCellSet() {
        return this.createCellSet();
    }

    @Override  // com.google.common.collect.ImmutableTable
    public SerializedForm createSerializedForm() {
        return SerializedForm.create(this, new int[]{0}, new int[]{0});
    }

    @Override  // com.google.common.collect.ImmutableTable
    public ImmutableCollection createValues() {
        return ImmutableSet.of(this.singleValue);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Collection createValues() {
        return this.createValues();
    }

    @Override  // com.google.common.collect.ImmutableTable
    public ImmutableMap rowMap() {
        ImmutableMap immutableMap0 = ImmutableMap.of(this.singleColumnKey, this.singleValue);
        return ImmutableMap.of(this.singleRowKey, immutableMap0);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Map rowMap() {
        return this.rowMap();
    }

    @Override  // com.google.common.collect.ImmutableTable
    public int size() {
        return 1;
    }
}

