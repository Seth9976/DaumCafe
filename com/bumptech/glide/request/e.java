package com.bumptech.glide.request;

public interface e {
    void begin();

    void clear();

    boolean isAnyResourceSet();

    boolean isCleared();

    boolean isComplete();

    boolean isEquivalentTo(e arg1);

    boolean isRunning();

    void pause();
}

