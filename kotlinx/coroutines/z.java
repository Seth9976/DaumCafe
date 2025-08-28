package kotlinx.coroutines;

import Z7.B;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.L;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;

public final class Z extends u0 implements Runnable {
    public static final Z INSTANCE = null;
    public static final String THREAD_NAME = "kotlinx.coroutines.DefaultExecutor";
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final long h;

    static {
        Z z0 = new Z();  // 初始化器: Lkotlinx/coroutines/u0;-><init>()V
        Z.INSTANCE = z0;
        p0.incrementUseCount$default(z0, false, 1, null);
        Z.h = TimeUnit.MILLISECONDS.toNanos(1000L);
    }

    @Override  // kotlinx.coroutines.v0
    public final Thread a() {
        return Z._thread == null ? this.f() : Z._thread;
    }

    @Override  // kotlinx.coroutines.v0
    public final void b(long v, s0 s00) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final void e() {
        __monitor_enter(this);
        try {
            if(Z.g()) {
                Z.debugStatus = 3;
                u0.e.set(this, null);
                u0.f.set(this, null);
                A.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                this.notifyAll();
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return;
    label_13:
        __monitor_exit(this);
    }

    @Override  // kotlinx.coroutines.u0
    public void enqueue(Runnable runnable0) {
        if(Z.debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.enqueue(runnable0);
    }

    public final void ensureStarted$kotlinx_coroutines_core() {
        __monitor_enter(this);
        try {
            Z.debugStatus = 0;
            this.f();
            while(Z.debugStatus == 0) {
                A.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                this.wait();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final Thread f() {
        Thread thread0;
        __monitor_enter(this);
        try {
            thread0 = Z._thread;
            if(thread0 == null) {
                thread0 = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                Z._thread = thread0;
                thread0.setContextClassLoader(Z.class.getClassLoader());
                thread0.setDaemon(true);
                thread0.start();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return thread0;
    }

    public static boolean g() {
        return Z.debugStatus == 2 || Z.debugStatus == 3;
    }

    @Override  // kotlinx.coroutines.u0
    public l0 invokeOnTimeout(long v, Runnable runnable0, m m0) {
        long v1 = x0.delayToNanos(v);
        if(v1 < 0x3FFFFFFFFFFFFFFFL) {
            b b0 = c.access$getTimeSource$p();
            long v2 = b0 == null ? System.nanoTime() : b0.nanoTime();
            l0 l00 = new r0(v1 + v2, runnable0);
            this.schedule(v2, ((s0)l00));
            return l00;
        }
        return f1.INSTANCE;
    }

    public final boolean isThreadPresent$kotlinx_coroutines_core() {
        return Z._thread != null;
    }

    @Override
    public void run() {
        L l0;
        long v2;
        long v1;
        long v;
        s1.INSTANCE.setEventLoop$kotlinx_coroutines_core(this);
        b b0 = c.access$getTimeSource$p();
        if(b0 != null) {
            b0.registerTimeLoopThread();
        }
        try {
            __monitor_enter(this);
        }
        catch(Throwable throwable0) {
            goto label_57;
        }
        try {
            if(!Z.g()) {
                Z.debugStatus = 1;
                A.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                this.notifyAll();
                goto label_13;
            }
            goto label_54;
        }
        catch(Throwable throwable1) {
            try {
                __monitor_exit(this);
                throw throwable1;
            label_13:
                __monitor_exit(this);
                v = 0x7FFFFFFFFFFFFFFFL;
                while(true) {
                label_15:
                    Thread.interrupted();
                    v1 = this.processNextEvent();
                    if(Long.compare(v1, 0x7FFFFFFFFFFFFFFFL) == 0) {
                        b b1 = c.access$getTimeSource$p();
                        v2 = b1 == null ? System.nanoTime() : b1.nanoTime();
                        if(v == 0x7FFFFFFFFFFFFFFFL) {
                            break;
                        }
                        goto label_24;
                    }
                    else {
                        v = 0x7FFFFFFFFFFFFFFFL;
                    }
                    goto label_35;
                }
            }
            catch(Throwable throwable0) {
                goto label_57;
            }
        }
        v = Z.h + v2;
    label_24:
        long v3 = v - v2;
        if(v3 <= 0L) {
            Z._thread = null;
            this.e();
            b b2 = c.access$getTimeSource$p();
            if(b2 != null) {
                b2.unregisterTimeLoopThread();
            }
            if(!this.d()) {
                this.a();
            }
            return;
        }
        try {
            v1 = B.coerceAtMost(v1, v3);
        label_35:
            if(v1 <= 0L) {
                goto label_15;
            }
            if(Z.g()) {
                goto label_46;
            }
            b b3 = c.access$getTimeSource$p();
            if(b3 == null) {
                l0 = null;
            }
            else {
                b3.parkNanos(this, v1);
                l0 = L.INSTANCE;
            }
            if(l0 != null) {
                goto label_15;
            }
            LockSupport.parkNanos(this, v1);
            goto label_15;
        }
        catch(Throwable throwable0) {
            goto label_57;
        }
    label_46:
        Z._thread = null;
        this.e();
        b b4 = c.access$getTimeSource$p();
        if(b4 != null) {
            b4.unregisterTimeLoopThread();
        }
        if(!this.d()) {
            this.a();
        }
        return;
        try {
        label_54:
            __monitor_exit(this);
            goto label_65;
        }
        catch(Throwable throwable0) {
        }
    label_57:
        Z._thread = null;
        this.e();
        b b5 = c.access$getTimeSource$p();
        if(b5 != null) {
            b5.unregisterTimeLoopThread();
        }
        if(!this.d()) {
            this.a();
        }
        throw throwable0;
    label_65:
        Z._thread = null;
        this.e();
        b b6 = c.access$getTimeSource$p();
        if(b6 != null) {
            b6.unregisterTimeLoopThread();
        }
        if(!this.d()) {
            this.a();
        }
    }

    @Override  // kotlinx.coroutines.u0
    public void shutdown() {
        Z.debugStatus = 4;
        super.shutdown();
    }

    public final void shutdownForTests(long v) {
        L l0;
        __monitor_enter(this);
        try {
            long v1 = System.currentTimeMillis();
            if(!Z.g()) {
                Z.debugStatus = 2;
            }
            while(Z.debugStatus != 3 && Z._thread != null) {
                Thread thread0 = Z._thread;
                if(thread0 != null) {
                    b b0 = c.access$getTimeSource$p();
                    if(b0 == null) {
                        l0 = null;
                    }
                    else {
                        b0.unpark(thread0);
                        l0 = L.INSTANCE;
                    }
                    if(l0 == null) {
                        LockSupport.unpark(thread0);
                    }
                }
                if(v1 + v - System.currentTimeMillis() <= 0L) {
                    break;
                }
                A.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
                this.wait(v);
            }
            Z.debugStatus = 0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

