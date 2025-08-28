package be;

import Zd.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class k {
    public static final h Companion;
    public static final k INSTANCE;
    public final g a;
    public int b;
    public boolean c;
    public long d;
    public final ArrayList e;
    public final ArrayList f;
    public final j g;
    public static final Logger h;

    static {
        k.Companion = new h(null);
        k.INSTANCE = new k(new i(c.threadFactory((c.okHttpName + " TaskRunner"), true)));
        Logger logger0 = Logger.getLogger(k.class.getName());
        A.checkNotNullExpressionValue(logger0, "getLogger(TaskRunner::class.java.name)");
        k.h = logger0;
    }

    public k(g g0) {
        A.checkNotNullParameter(g0, "backend");
        super();
        this.a = g0;
        this.b = 10000;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new j(this);
    }

    public final void a(a a0, long v) {
        if(c.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        f f0 = a0.getQueue$okhttp();
        A.checkNotNull(f0);
        if(f0.getActiveTask$okhttp() != a0) {
            throw new IllegalStateException("Check failed.");
        }
        f0.setCancelActiveTask$okhttp(false);
        f0.setActiveTask$okhttp(null);
        this.e.remove(f0);
        if(v != -1L && !f0.getCancelActiveTask$okhttp() && !f0.getShutdown$okhttp()) {
            f0.scheduleAndDecide$okhttp(a0, v, true);
        }
        if(!f0.getFutureTasks$okhttp().isEmpty()) {
            this.f.add(f0);
        }
    }

    public static final Logger access$getLogger$cp() {
        return k.h;
    }

    public static final void access$runTask(k k0, a a0) {
        long v;
        k0.getClass();
        if(c.assertionsEnabled && Thread.holdsLock(k0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + k0);
        }
        Thread thread0 = Thread.currentThread();
        String s = thread0.getName();
        thread0.setName(a0.getName());
        try {
            v = a0.runOnce();
        }
        catch(Throwable throwable0) {
            __monitor_enter(k0);
            try {
                k0.a(a0, -1L);
            }
            catch(Throwable throwable1) {
                __monitor_exit(k0);
                throw throwable1;
            }
            __monitor_exit(k0);
            thread0.setName(s);
            throw throwable0;
        }
        __monitor_enter(k0);
        try {
            k0.a(a0, v);
        }
        catch(Throwable throwable2) {
            __monitor_exit(k0);
            throw throwable2;
        }
        __monitor_exit(k0);
        thread0.setName(s);
    }

    public final List activeQueues() {
        List list0;
        __monitor_enter(this);
        try {
            list0 = s0.plus(this.e, this.f);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return list0;
    }

    public final a awaitTaskToRun() {
        boolean z;
        i i1;
        if(c.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        while(true) {
            ArrayList arrayList0 = this.f;
            if(arrayList0.isEmpty()) {
                return null;
            }
            g g0 = this.a;
            i i0 = (i)g0;
            long v = i0.nanoTime();
            long v1 = 0x7FFFFFFFFFFFFFFFL;
            a a0 = null;
            Iterator iterator0 = arrayList0.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    i1 = i0;
                    z = false;
                    break;
                }
                Object object0 = iterator0.next();
                a a1 = (a)((f)object0).getFutureTasks$okhttp().get(0);
                i1 = i0;
                long v2 = Math.max(0L, a1.getNextExecuteNanoTime$okhttp() - v);
                if(v2 > 0L) {
                    v1 = Math.min(v2, v1);
                }
                else if(a0 == null) {
                    a0 = a1;
                }
                else {
                    z = true;
                    break;
                }
                i0 = i1;
            }
            if(a0 != null) {
                if(c.assertionsEnabled && !Thread.holdsLock(this)) {
                    throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
                }
                a0.setNextExecuteNanoTime$okhttp(-1L);
                f f0 = a0.getQueue$okhttp();
                A.checkNotNull(f0);
                f0.getFutureTasks$okhttp().remove(a0);
                arrayList0.remove(f0);
                f0.setActiveTask$okhttp(a0);
                this.e.add(f0);
                if(z || !this.c && !arrayList0.isEmpty()) {
                    i1.execute(this.g);
                }
                return a0;
            }
            if(this.c) {
                if(v1 < this.d - v) {
                    i1.coordinatorNotify(this);
                }
                return null;
            }
            try {
                try {
                    this.c = true;
                    this.d = v + v1;
                    ((i)g0).coordinatorWait(this, v1);
                }
                catch(InterruptedException unused_ex) {
                    this.cancelAll();
                }
            }
            catch(Throwable throwable0) {
                this.c = false;
                throw throwable0;
            }
            this.c = false;
        }
    }

    public final void cancelAll() {
        ArrayList arrayList0 = this.e;
        for(int v = arrayList0.size() - 1; -1 < v; --v) {
            ((f)arrayList0.get(v)).cancelAllAndDecide$okhttp();
        }
        ArrayList arrayList1 = this.f;
        for(int v1 = arrayList1.size() - 1; -1 < v1; --v1) {
            f f0 = (f)arrayList1.get(v1);
            f0.cancelAllAndDecide$okhttp();
            if(f0.getFutureTasks$okhttp().isEmpty()) {
                arrayList1.remove(v1);
            }
        }
    }

    public final g getBackend() {
        return this.a;
    }

    public final void kickCoordinator$okhttp(f f0) {
        A.checkNotNullParameter(f0, "taskQueue");
        if(c.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if(f0.getActiveTask$okhttp() == null) {
            ArrayList arrayList0 = this.f;
            if(f0.getFutureTasks$okhttp().isEmpty()) {
                arrayList0.remove(f0);
            }
            else {
                c.addIfAbsent(arrayList0, f0);
            }
        }
        g g0 = this.a;
        if(this.c) {
            ((i)g0).coordinatorNotify(this);
            return;
        }
        ((i)g0).execute(this.g);
    }

    public final f newQueue() {
        __monitor_enter(this);
        int v = this.b;
        this.b = v + 1;
        __monitor_exit(this);
        return new f(this, "Q" + v);
    }
}

