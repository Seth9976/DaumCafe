package com.google.common.cache;

public interface p0 {
    long getAccessTime();

    int getHash();

    Object getKey();

    p0 getNext();

    p0 getNextInAccessQueue();

    p0 getNextInWriteQueue();

    p0 getPreviousInAccessQueue();

    p0 getPreviousInWriteQueue();

    X getValueReference();

    long getWriteTime();

    void setAccessTime(long arg1);

    void setNextInAccessQueue(p0 arg1);

    void setNextInWriteQueue(p0 arg1);

    void setPreviousInAccessQueue(p0 arg1);

    void setPreviousInWriteQueue(p0 arg1);

    void setValueReference(X arg1);

    void setWriteTime(long arg1);
}

