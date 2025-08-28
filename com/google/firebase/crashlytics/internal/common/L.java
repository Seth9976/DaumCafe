package com.google.firebase.crashlytics.internal.common;

public final class l implements Runnable {
    public final p b;

    public l(p p0) {
        super();
        this.b = p0;
    }

    @Override
    public void run() {
        this.b.d.set(Boolean.TRUE);
    }
}

