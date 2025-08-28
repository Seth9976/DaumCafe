package com.google.common.collect;

final class RegularImmutableBiMap extends ImmutableBiMap {
    static final RegularImmutableBiMap EMPTY;
    final transient Object[] alternatingKeysAndValues;
    private final transient RegularImmutableBiMap inverse;
    private final transient Object keyHashTable;
    private final transient int keyOffset;
    private final transient int size;

    static {
        RegularImmutableBiMap.EMPTY = new RegularImmutableBiMap();
    }

    private RegularImmutableBiMap() {
        super();
        this.keyHashTable = null;
        this.alternatingKeysAndValues = new Object[0];
        this.keyOffset = 0;
        this.size = 0;
        this.inverse = this;
    }

    private RegularImmutableBiMap(Object object0, Object[] arr_object, int v, RegularImmutableBiMap regularImmutableBiMap0) {
        super();
        this.keyHashTable = object0;
        this.alternatingKeysAndValues = arr_object;
        this.keyOffset = 1;
        this.size = v;
        this.inverse = regularImmutableBiMap0;
    }

    public RegularImmutableBiMap(Object[] arr_object, int v) {
        super();
        this.alternatingKeysAndValues = arr_object;
        this.size = v;
        this.keyOffset = 0;
        int v1 = v < 2 ? 0 : ImmutableSet.chooseTableSize(v);
        this.keyHashTable = RegularImmutableMap.createHashTableOrThrow(arr_object, v, v1, 0);
        this.inverse = new RegularImmutableBiMap(RegularImmutableMap.createHashTableOrThrow(arr_object, v, v1, 1), arr_object, v, this);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, this.keyOffset, this.size);
    }

    @Override  // com.google.common.collect.ImmutableMap
    public ImmutableSet createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, this.keyOffset, this.size));
    }

    @Override  // com.google.common.collect.ImmutableMap
    public Object get(Object object0) {
        Object object1 = RegularImmutableMap.get(this.keyHashTable, this.alternatingKeysAndValues, this.size, this.keyOffset, object0);
        return object1 == null ? null : object1;
    }

    @Override  // com.google.common.collect.ImmutableBiMap
    public ImmutableBiMap inverse() {
        return this.inverse;
    }

    @Override  // com.google.common.collect.ImmutableBiMap
    public f0 inverse() {
        return this.inverse();
    }

    @Override  // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override
    public int size() {
        return this.size;
    }
}

