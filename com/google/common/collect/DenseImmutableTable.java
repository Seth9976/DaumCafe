package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Map;
import java.util.Objects;

final class DenseImmutableTable extends RegularImmutableTable {
    final class Column extends ImmutableArrayMap {
        private final int columnIndex;

        public Column(DenseImmutableTable denseImmutableTable0, int v) {
            DenseImmutableTable.this = denseImmutableTable0;
            super(denseImmutableTable0.columnCounts[v]);
            this.columnIndex = v;
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public Object getValue(int v) {
            Object[][] arr2_object = DenseImmutableTable.this.values;
            return arr2_object[v][this.columnIndex];
        }

        @Override  // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return true;
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public ImmutableMap keyToIndex() {
            return DenseImmutableTable.this.rowKeyToIndex;
        }
    }

    final class ColumnMap extends ImmutableArrayMap {
        private ColumnMap(DenseImmutableTable denseImmutableTable0) {
            DenseImmutableTable.this = denseImmutableTable0;
            super(denseImmutableTable0.columnCounts.length);
        }

        public ColumnMap(DenseImmutableTable denseImmutableTable0, F0 f00) {
            this(denseImmutableTable0);
        }

        public ImmutableMap getValue(int v) {
            return new Column(DenseImmutableTable.this, v);
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public Object getValue(int v) {
            return this.getValue(v);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return false;
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public ImmutableMap keyToIndex() {
            return DenseImmutableTable.this.columnKeyToIndex;
        }
    }

    static abstract class ImmutableArrayMap extends IteratorBasedImmutableMap {
        private final int size;

        public ImmutableArrayMap(int v) {
            super();
            this.size = v;
        }

        // 去混淆评级： 低(20)
        @Override  // com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap
        public ImmutableSet createKeySet() {
            return this.isFull() ? this.keyToIndex().keySet() : super.createKeySet();
        }

        @Override  // com.google.common.collect.ImmutableMap$IteratorBasedImmutableMap
        public x7 entryIterator() {
            return new G0(this);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public Object get(Object object0) {
            Integer integer0 = (Integer)this.keyToIndex().get(object0);
            return integer0 == null ? null : this.getValue(((int)integer0));
        }

        public Object getKey(int v) {
            return this.keyToIndex().keySet().asList().get(v);
        }

        public abstract Object getValue(int arg1);

        private boolean isFull() {
            int v = this.keyToIndex().size();
            return this.size == v;
        }

        public abstract ImmutableMap keyToIndex();

        @Override
        public int size() {
            return this.size;
        }
    }

    final class Row extends ImmutableArrayMap {
        private final int rowIndex;

        public Row(DenseImmutableTable denseImmutableTable0, int v) {
            DenseImmutableTable.this = denseImmutableTable0;
            super(denseImmutableTable0.rowCounts[v]);
            this.rowIndex = v;
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public Object getValue(int v) {
            return DenseImmutableTable.this.values[this.rowIndex][v];
        }

        @Override  // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return true;
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public ImmutableMap keyToIndex() {
            return DenseImmutableTable.this.columnKeyToIndex;
        }
    }

    final class RowMap extends ImmutableArrayMap {
        private RowMap(DenseImmutableTable denseImmutableTable0) {
            DenseImmutableTable.this = denseImmutableTable0;
            super(denseImmutableTable0.rowCounts.length);
        }

        public RowMap(DenseImmutableTable denseImmutableTable0, F0 f00) {
            this(denseImmutableTable0);
        }

        public ImmutableMap getValue(int v) {
            return new Row(DenseImmutableTable.this, v);
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public Object getValue(int v) {
            return this.getValue(v);
        }

        @Override  // com.google.common.collect.ImmutableMap
        public boolean isPartialView() {
            return false;
        }

        @Override  // com.google.common.collect.DenseImmutableTable$ImmutableArrayMap
        public ImmutableMap keyToIndex() {
            return DenseImmutableTable.this.rowKeyToIndex;
        }
    }

    private final int[] cellColumnIndices;
    private final int[] cellRowIndices;
    private final int[] columnCounts;
    private final ImmutableMap columnKeyToIndex;
    private final ImmutableMap columnMap;
    private final int[] rowCounts;
    private final ImmutableMap rowKeyToIndex;
    private final ImmutableMap rowMap;
    private final Object[][] values;

    public DenseImmutableTable(ImmutableList immutableList0, ImmutableSet immutableSet0, ImmutableSet immutableSet1) {
        super();
        int[] arr_v = new int[2];
        arr_v[1] = immutableSet1.size();
        arr_v[0] = immutableSet0.size();
        this.values = (Object[][])Array.newInstance(Object.class, arr_v);
        ImmutableMap immutableMap0 = T4.e(immutableSet0);
        this.rowKeyToIndex = immutableMap0;
        ImmutableMap immutableMap1 = T4.e(immutableSet1);
        this.columnKeyToIndex = immutableMap1;
        this.rowCounts = new int[immutableMap0.size()];
        this.columnCounts = new int[immutableMap1.size()];
        int[] arr_v1 = new int[immutableList0.size()];
        int[] arr_v2 = new int[immutableList0.size()];
        for(int v = 0; v < immutableList0.size(); ++v) {
            W6 w60 = (W6)immutableList0.get(v);
            Object object0 = w60.getRowKey();
            Object object1 = w60.getColumnKey();
            Integer integer0 = (Integer)this.rowKeyToIndex.get(object0);
            Objects.requireNonNull(integer0);
            int v1 = (int)integer0;
            Integer integer1 = (Integer)this.columnKeyToIndex.get(object1);
            Objects.requireNonNull(integer1);
            int v2 = (int)integer1;
            this.checkNoDuplicate(object0, object1, this.values[v1][v2], w60.getValue());
            Object[] arr_object = this.values[v1];
            arr_object[v2] = w60.getValue();
            ++this.rowCounts[v1];
            ++this.columnCounts[v2];
            arr_v1[v] = v1;
            arr_v2[v] = v2;
        }
        this.cellRowIndices = arr_v1;
        this.cellColumnIndices = arr_v2;
        this.rowMap = new RowMap(this, null);
        this.columnMap = new ColumnMap(this, null);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public ImmutableMap columnMap() {
        return ImmutableMap.copyOf(this.columnMap);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Map columnMap() {
        return this.columnMap();
    }

    @Override  // com.google.common.collect.ImmutableTable
    public SerializedForm createSerializedForm() {
        return SerializedForm.create(this, this.cellRowIndices, this.cellColumnIndices);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Object get(Object object0, Object object1) {
        Integer integer0 = (Integer)this.rowKeyToIndex.get(object0);
        Integer integer1 = (Integer)this.columnKeyToIndex.get(object1);
        return integer0 == null || integer1 == null ? null : this.values[((int)integer0)][((int)integer1)];
    }

    @Override  // com.google.common.collect.RegularImmutableTable
    public W6 getCell(int v) {
        int v1 = this.cellRowIndices[v];
        int v2 = this.cellColumnIndices[v];
        Object object0 = this.rowKeySet().asList().get(v1);
        Object object1 = this.columnKeySet().asList().get(v2);
        Object object2 = this.values[v1][v2];
        Objects.requireNonNull(object2);
        return ImmutableTable.cellOf(object0, object1, object2);
    }

    @Override  // com.google.common.collect.RegularImmutableTable
    public Object getValue(int v) {
        Object object0 = this.values[this.cellRowIndices[v]][this.cellColumnIndices[v]];
        Objects.requireNonNull(object0);
        return object0;
    }

    @Override  // com.google.common.collect.ImmutableTable
    public ImmutableMap rowMap() {
        return ImmutableMap.copyOf(this.rowMap);
    }

    @Override  // com.google.common.collect.ImmutableTable
    public Map rowMap() {
        return this.rowMap();
    }

    @Override  // com.google.common.collect.RegularImmutableTable
    public int size() {
        return this.cellRowIndices.length;
    }
}

