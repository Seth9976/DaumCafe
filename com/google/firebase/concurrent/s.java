package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledExecutorService;

public interface s extends q, ScheduledExecutorService {
    @Override  // com.google.firebase.concurrent.q
    boolean isPaused();

    @Override  // com.google.firebase.concurrent.q
    void pause();

    @Override  // com.google.firebase.concurrent.q
    void resume();
}

