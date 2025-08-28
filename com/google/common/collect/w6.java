package com.google.common.collect;

public interface W6 {
    @Override
    boolean equals(Object arg1);

    Object getColumnKey();

    Object getRowKey();

    Object getValue();

    @Override
    int hashCode();
}

