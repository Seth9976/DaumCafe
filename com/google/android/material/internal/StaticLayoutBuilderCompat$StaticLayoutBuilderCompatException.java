package com.google.android.material.internal;

class StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException extends Exception {
    public StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException(Throwable throwable0) {
        super("Error thrown initializing StaticLayout " + throwable0.getMessage(), throwable0);
    }
}

