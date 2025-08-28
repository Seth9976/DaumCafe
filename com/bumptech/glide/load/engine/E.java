package com.bumptech.glide.load.engine;

import D2.m;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class e {
    public final boolean a;
    public final ExecutorService b;
    public final HashMap c;
    public final ReferenceQueue d;
    public G e;
    public volatile boolean f;

    public e(boolean z) {
        ExecutorService executorService0 = Executors.newSingleThreadExecutor(new b());  // 初始化器: Ljava/lang/Object;-><init>()V
        super();
        this.c = new HashMap();
        this.d = new ReferenceQueue();
        this.a = z;
        this.b = executorService0;
        executorService0.execute(new c(this));
    }

    public final void a(m m0, Q q0) {
        __monitor_enter(this);
        try {
            d d0 = new d(m0, q0, this.d, this.a);
            d d1 = (d)this.c.put(m0, d0);
            if(d1 != null) {
                d1.c = null;
                d1.clear();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void b(d d0) {
        __monitor_enter(this);
        try {
            this.c.remove(d0.a);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(d0.b) {
            X x0 = d0.c;
            if(x0 != null) {
                __monitor_exit(this);
                Q q0 = new Q(x0, true, false, d0.a, this.e);
                this.e.onResourceReleased(d0.a, q0);
                return;
            }
        }
        __monitor_exit(this);
    }
}

