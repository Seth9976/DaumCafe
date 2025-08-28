package com.google.common.collect;

import java.io.Serializable;

final class Tables.ImmutableCell extends Z6 implements Serializable {
    private final Object columnKey;
    private final Object rowKey;
    private static final long serialVersionUID;
    private final Object value;

    public Tables.ImmutableCell(Object object0, Object object1, Object object2) {
        super();
        this.rowKey = object0;
        this.columnKey = object1;
        this.value = object2;
    }

    @Override  // com.google.common.collect.Z6
    public Object getColumnKey() {
        return this.columnKey;
    }

    @Override  // com.google.common.collect.Z6
    public Object getRowKey() {
        return this.rowKey;
    }

    @Override  // com.google.common.collect.Z6
    public Object getValue() {
        return this.value;
    }
}

