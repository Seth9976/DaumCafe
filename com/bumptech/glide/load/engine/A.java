package com.bumptech.glide.load.engine;

import android.os.Process;

public final class a implements Runnable {
    public final Runnable b;

    public a(Runnable runnable0) {
        super();
        this.b = runnable0;
    }

    @Override
    public void run() {
        Process.setThreadPriority(10);
        this.b.run();
    }
}

