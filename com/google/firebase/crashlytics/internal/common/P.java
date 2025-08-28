package com.google.firebase.crashlytics.internal.common;

import N4.j;
import N4.m;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class p {
    public final Executor a;
    public j b;
    public final Object c;
    public final ThreadLocal d;

    public p(Executor executor0) {
        super();
        this.b = m.forResult(null);
        this.c = new Object();
        this.d = new ThreadLocal();
        this.a = executor0;
        executor0.execute(new l(this));
    }

    public void checkRunningOnThread() {
        Object object0 = this.d.get();
        if(!Boolean.TRUE.equals(object0)) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor getExecutor() {
        return this.a;
    }

    public j submit(Callable callable0) {
        j j1;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            j j0 = this.b;
            n n0 = new n(callable0);
            j1 = j0.continueWith(this.a, n0);
            o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
            this.b = j1.continueWith(this.a, o0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return j1;
    }

    public j submitTask(Callable callable0) {
        j j1;
        Object object0 = this.c;
        __monitor_enter(object0);
        try {
            j j0 = this.b;
            n n0 = new n(callable0);
            j1 = j0.continueWithTask(this.a, n0);
            o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
            this.b = j1.continueWith(this.a, o0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return j1;
    }
}

