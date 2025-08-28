package com.google.common.cache;

public interface b {
    void recordEviction();

    void recordHits(int arg1);

    void recordLoadException(long arg1);

    void recordLoadSuccess(long arg1);

    void recordMisses(int arg1);

    w snapshot();
}

