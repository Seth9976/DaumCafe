package com.google.common.collect;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Objects;

final class SparseImmutableTable extends RegularImmutableTable {
    static final ImmutableTable EMPTY;
    private final int[] cellColumnInRowIndices;
    private final int[] cellRowIndices;
    private final ImmutableMap columnMap;
    private final ImmutableMap rowMap;

    static {
        SparseImmutableTable.EMPTY = new SparseImmutableTable(ImmutableList.of(), ImmutableSet.of(), ImmutableSet.of());
    }

    public SparseImmutableTable(ImmutableList immutableList0, ImmutableSet immutableSet0, ImmutableSet immutableSet1) {
        super();
        ImmutableMap immutableMap0 = T4.e(immutableSet0);
        LinkedHashMap linkedHashMap0 = T4.newLinkedHashMap();
        for(Object object0: immutableSet0) {
            linkedHashMap0.put(object0, new LinkedHashMap());
        }
        LinkedHashMap linkedHashMap1 = T4.newLinkedHashMap();
        for(Object object1: immutableSet1) {
            linkedHashMap1.put(object1, new LinkedHashMap());
        }
        int[] arr_v = new int[immutableList0.size()];
        int[] arr_v1 = new int[immutableList0.size()];
        for(int v = 0; v < immutableList0.size(); ++v) {
            W6 w60 = (W6)immutableList0.get(v);
            Object object2 = w60.getRowKey();
            Object object3 = w60.getColumnKey();
            Object object4 = w60.getValue();
            Integer integer0 = (Integer)immutableMap0.get(object2);
            Objects.requireNonNull(integer0);
            arr_v[v] = (int)integer0;
            Map map0 = (Map)linkedHashMap0.get(object2);
            Objects.requireNonNull(map0);
            arr_v1[v] = map0.size();
            this.checkNoDuplicate(object2, object3, map0.put(object3, object4), object4);
            Map map1 = (Map)linkedHashMap1.get(object3);
            Objects.requireNonNull(map1);
            map1.put(object2, object4);
        }
        this.cellRowIndices = arr_v;
        this.cellColumnInRowIndices = arr_v1;
        V1 v10 = new V1(linkedHashMap0.size());
        for(Object object5: linkedHashMap0.entrySet()) {
            v10.put(((Map.Entry)object5).getKey(), ImmutableMap.copyOf(((Map)((Map.Entry)object5).getValue())));
        }
        this.rowMap = v10.buildOrThrow();
        V1 v11 = new V1(linkedHashMap1.size());
        for(Object object6: linkedHashMap1.entrySet()) {
            v11.put(((Map.Entry)object6).getKey(), ImmutableMap.copyOf(((Map)((Map.Entry)object6).getValue())));
        }
        this.columnMap = v11.buildOrThrow();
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
        ImmutableMap immutableMap0 = T4.e(this.columnKeySet());
        int[] arr_v = new int[this.cellSet().size()];
        int v = 0;
        for(Object object0: this.cellSet()) {
            Integer integer0 = (Integer)immutableMap0.get(((W6)object0).getColumnKey());
            Objects.requireNonNull(integer0);
            arr_v[v] = (int)integer0;
            ++v;
        }
        return SerializedForm.create(this, this.cellRowIndices, arr_v);
    }

    @Override  // com.google.common.collect.RegularImmutableTable
    public W6 getCell(int v) {
        int v1 = this.cellRowIndices[v];
        Map.Entry map$Entry0 = (Map.Entry)this.rowMap.entrySet().asList().get(v1);
        ImmutableMap immutableMap0 = (ImmutableMap)map$Entry0.getValue();
        int v2 = this.cellColumnInRowIndices[v];
        Map.Entry map$Entry1 = (Map.Entry)immutableMap0.entrySet().asList().get(v2);
        return ImmutableTable.cellOf(map$Entry0.getKey(), map$Entry1.getKey(), map$Entry1.getValue());
    }

    @Override  // com.google.common.collect.RegularImmutableTable
    public Object getValue(int v) {
        int v1 = this.cellRowIndices[v];
        ImmutableMap immutableMap0 = (ImmutableMap)this.rowMap.values().asList().get(v1);
        int v2 = this.cellColumnInRowIndices[v];
        return immutableMap0.values().asList().get(v2);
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

