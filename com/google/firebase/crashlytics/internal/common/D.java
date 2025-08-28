package com.google.firebase.crashlytics.internal.common;

import android.os.Process;

public abstract class d implements Runnable {
    public d() {
        super();
    }

    public abstract void onRun();

    @Override
    public final void run() {
        Process.setThreadPriority(10);
        this.onRun();
    }
}

