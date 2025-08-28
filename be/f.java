package be;

import Zd.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class f {
    public final k a;
    public final String b;
    public boolean c;
    public a d;
    public final ArrayList e;
    public boolean f;

    public f(k k0, String s) {
        A.checkNotNullParameter(k0, "taskRunner");
        A.checkNotNullParameter(s, "name");
        super();
        this.a = k0;
        this.b = s;
        this.e = new ArrayList();
    }

    public final void cancelAll() {
        if(c.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        k k0 = this.a;
        __monitor_enter(k0);
        try {
            if(this.cancelAllAndDecide$okhttp()) {
                this.a.kickCoordinator$okhttp(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
        __monitor_exit(k0);
    }

    public final boolean cancelAllAndDecide$okhttp() {
        a a0 = this.d;
        if(a0 != null) {
            A.checkNotNull(a0);
            if(a0.getCancelable()) {
                this.f = true;
            }
        }
        ArrayList arrayList0 = this.e;
        int v = arrayList0.size() - 1;
        boolean z = false;
        while(-1 < v) {
            if(((a)arrayList0.get(v)).getCancelable()) {
                a a1 = (a)arrayList0.get(v);
                if(k.Companion.getLogger().isLoggable(Level.FINE)) {
                    b.access$log(a1, this, "canceled");
                }
                arrayList0.remove(v);
                z = true;
            }
            --v;
        }
        return z;
    }

    public final void execute(String s, long v, boolean z, U7.a a0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(a0, "block");
        this.schedule(new d(s, z, a0), v);
    }

    public static void execute$default(f f0, String s, long v, boolean z, U7.a a0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0L;
        }
        if((v1 & 4) != 0) {
            z = true;
        }
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(a0, "block");
        f0.schedule(new d(s, z, a0), v);
    }

    public final a getActiveTask$okhttp() {
        return this.d;
    }

    public final boolean getCancelActiveTask$okhttp() {
        return this.f;
    }

    public final List getFutureTasks$okhttp() {
        return this.e;
    }

    public final String getName$okhttp() {
        return this.b;
    }

    public final List getScheduledTasks() {
        List list0;
        k k0 = this.a;
        __monitor_enter(k0);
        try {
            list0 = s0.toList(this.e);
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
        __monitor_exit(k0);
        return list0;
    }

    public final boolean getShutdown$okhttp() {
        return this.c;
    }

    public final k getTaskRunner$okhttp() {
        return this.a;
    }

    public final CountDownLatch idleLatch() {
        CountDownLatch countDownLatch2;
        CountDownLatch countDownLatch1;
        be.c c0;
        CountDownLatch countDownLatch0;
        a a0;
        k k0 = this.a;
        __monitor_enter(k0);
        try {
            if(this.d != null || !this.e.isEmpty()) {
                a0 = this.d;
                if(!(a0 instanceof be.c)) {
                    Iterator iterator0 = this.e.iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            goto label_14;
                        }
                        Object object0 = iterator0.next();
                        a a1 = (a)object0;
                        if(a1 instanceof be.c) {
                            countDownLatch0 = ((be.c)a1).getLatch();
                            goto label_11;
                        }
                    }
                }
                goto label_19;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
    label_11:
        __monitor_exit(k0);
        return countDownLatch0;
        try {
        label_14:
            c0 = new be.c();
            if(this.scheduleAndDecide$okhttp(c0, 0L, false)) {
                this.a.kickCoordinator$okhttp(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
        __monitor_exit(k0);
        return c0.getLatch();
        try {
        label_19:
            countDownLatch1 = ((be.c)a0).getLatch();
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
        __monitor_exit(k0);
        return countDownLatch1;
        try {
        label_22:
            countDownLatch2 = new CountDownLatch(0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
        __monitor_exit(k0);
        return countDownLatch2;
    }

    public final void schedule(a a0, long v) {
        A.checkNotNullParameter(a0, "task");
        k k0 = this.a;
        __monitor_enter(k0);
        try {
            if(this.c) {
                if(!a0.getCancelable()) {
                    if(k.Companion.getLogger().isLoggable(Level.FINE)) {
                        b.access$log(a0, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
                if(k.Companion.getLogger().isLoggable(Level.FINE)) {
                    b.access$log(a0, this, "schedule canceled (queue is shutdown)");
                }
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
    label_10:
        __monitor_exit(k0);
        return;
        try {
        label_12:
            if(this.scheduleAndDecide$okhttp(a0, v, false)) {
                this.a.kickCoordinator$okhttp(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
        __monitor_exit(k0);
    }

    public final void schedule(String s, long v, U7.a a0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(a0, "block");
        this.schedule(new e(s, a0), v);
    }

    public static void schedule$default(f f0, a a0, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0L;
        }
        f0.schedule(a0, v);
    }

    public static void schedule$default(f f0, String s, long v, U7.a a0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0L;
        }
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(a0, "block");
        f0.schedule(new e(s, a0), v);
    }

    public final boolean scheduleAndDecide$okhttp(a a0, long v, boolean z) {
        A.checkNotNullParameter(a0, "task");
        a0.initQueue$okhttp(this);
        long v1 = ((i)this.a.getBackend()).nanoTime();
        long v2 = v1 + v;
        ArrayList arrayList0 = this.e;
        int v3 = arrayList0.indexOf(a0);
        if(v3 != -1) {
            if(a0.getNextExecuteNanoTime$okhttp() <= v2) {
                if(k.Companion.getLogger().isLoggable(Level.FINE)) {
                    b.access$log(a0, this, "already scheduled");
                }
                return false;
            }
            arrayList0.remove(v3);
        }
        a0.setNextExecuteNanoTime$okhttp(v2);
        if(k.Companion.getLogger().isLoggable(Level.FINE)) {
            b.access$log(a0, this, (z ? "run again after " + b.formatDuration(v2 - v1) : "scheduled after " + b.formatDuration(v2 - v1)));
        }
        int v4 = 0;
        Iterator iterator0 = arrayList0.iterator();
        while(true) {
            if(!iterator0.hasNext()) {
                v4 = -1;
                break;
            }
            Object object0 = iterator0.next();
            if(((a)object0).getNextExecuteNanoTime$okhttp() - v1 > v) {
                break;
            }
            ++v4;
        }
        if(v4 == -1) {
            v4 = arrayList0.size();
        }
        arrayList0.add(v4, a0);
        return v4 == 0;
    }

    public final void setActiveTask$okhttp(a a0) {
        this.d = a0;
    }

    public final void setCancelActiveTask$okhttp(boolean z) {
        this.f = z;
    }

    public final void setShutdown$okhttp(boolean z) {
        this.c = z;
    }

    public final void shutdown() {
        if(c.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        k k0 = this.a;
        __monitor_enter(k0);
        try {
            this.c = true;
            if(this.cancelAllAndDecide$okhttp()) {
                this.a.kickCoordinator$okhttp(this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(k0);
            throw throwable0;
        }
        __monitor_exit(k0);
    }

    @Override
    public String toString() {
        return this.b;
    }
}

