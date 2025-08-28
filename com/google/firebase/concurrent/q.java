package com.google.firebase.concurrent;

import java.util.concurrent.ExecutorService;

public interface q extends o, ExecutorService {
    @Override  // com.google.firebase.concurrent.o
    boolean isPaused();

    @Override  // com.google.firebase.concurrent.o
    void pause();

    @Override  // com.google.firebase.concurrent.o
    void resume();
}

