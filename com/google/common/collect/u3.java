package com.google.common.collect;

public interface U3 extends A3 {
    void clearValue();

    @Override  // com.google.common.collect.A3
    int getHash();

    @Override  // com.google.common.collect.A3
    Object getKey();

    @Override  // com.google.common.collect.A3
    A3 getNext();

    @Override  // com.google.common.collect.A3
    Object getValue();

    V3 getValueReference();
}

