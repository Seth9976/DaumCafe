package com.google.firebase.concurrent;

import java.util.concurrent.Executor;

public interface o extends Executor {
    boolean isPaused();

    void pause();

    void resume();
}

