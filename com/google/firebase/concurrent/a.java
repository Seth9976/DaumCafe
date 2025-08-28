package com.google.firebase.concurrent;

import Bd.e;
import android.os.StrictMode.ThreadPolicy;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

public final class a implements ThreadFactory {
    public final AtomicLong b;
    public final String c;
    public final int d;
    public final StrictMode.ThreadPolicy e;
    public static final ThreadFactory f;

    static {
        a.f = Executors.defaultThreadFactory();
    }

    public a(String s, int v, StrictMode.ThreadPolicy strictMode$ThreadPolicy0) {
        super();
        this.b = new AtomicLong();
        this.c = s;
        this.d = v;
        this.e = strictMode$ThreadPolicy0;
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        e e0 = new e(21, this, runnable0);
        Thread thread0 = a.f.newThread(e0);
        long v = this.b.getAndIncrement();
        thread0.setName(this.c + " Thread #" + v);
        return thread0;
    }
}

