package H8;

import B.e;
import Z7.B;
import androidx.compose.animation.j0;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.Y;
import kotlinx.coroutines.b;
import kotlinx.coroutines.internal.I;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState;

public final class d implements Closeable, Executor {
    public static final a Companion = null;
    public static final int MAX_SUPPORTED_POOL_SIZE = 0x1FFFFE;
    public static final int MIN_SUPPORTED_POOL_SIZE = 1;
    public static final N NOT_IN_STACK;
    private volatile int _isTerminated$volatile;
    public static final AtomicLongFieldUpdater b;
    public static final AtomicLongFieldUpdater c;
    private volatile long controlState$volatile;
    public final int corePoolSize;
    public static final AtomicIntegerFieldUpdater d;
    public final g globalBlockingQueue;
    public final g globalCpuQueue;
    public final long idleWorkerKeepAliveNs;
    public final int maxPoolSize;
    private volatile long parkedWorkersStack$volatile;
    public final String schedulerName;
    public final I workers;

    static {
        d.Companion = new a(null);
        d.b = AtomicLongFieldUpdater.newUpdater(d.class, "parkedWorkersStack$volatile");
        d.c = AtomicLongFieldUpdater.newUpdater(d.class, "controlState$volatile");
        d.d = AtomicIntegerFieldUpdater.newUpdater(d.class, "_isTerminated$volatile");
        d.NOT_IN_STACK = new N("NOT_IN_STACK");
    }

    public d(int v, int v1, long v2, String s) {
        super();
        this.corePoolSize = v;
        this.maxPoolSize = v1;
        this.idleWorkerKeepAliveNs = v2;
        this.schedulerName = s;
        if(v < 1) {
            throw new IllegalArgumentException(("Core pool size " + v + " should be at least 1").toString());
        }
        if(v1 < v) {
            throw new IllegalArgumentException(("Max pool size " + v1 + " should be greater than or equals to core pool size " + v).toString());
        }
        if(v1 > 0x1FFFFE) {
            throw new IllegalArgumentException(("Max pool size " + v1 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if(v2 <= 0L) {
            throw new IllegalArgumentException(androidx.compose.ui.contentcapture.a.j(v2, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.globalCpuQueue = new g();
        this.globalBlockingQueue = new g();
        this.workers = new I((v + 1) * 2);
        this.controlState$volatile = ((long)v) << 42;
        this._isTerminated$volatile = 0;
    }

    public d(int v, int v1, long v2, String s, int v3, s s1) {
        if((v3 & 4) != 0) {
            v2 = o.IDLE_WORKER_KEEP_ALIVE_NS;
        }
        if((v3 & 8) != 0) {
            s = o.DEFAULT_SCHEDULER_NAME;
        }
        this(v, v1, v2, s);
    }

    public final int a() {
        c c0;
        int v1;
        I i0 = this.workers;
        __monitor_enter(i0);
        try {
            if(!this.isTerminated()) {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = d.c;
                long v = atomicLongFieldUpdater0.get(this);
                v1 = B.coerceAtLeast(((int)(v & 0x1FFFFFL)) - ((int)((v & 0x3FFFFE00000L) >> 21)), 0);
                if(v1 >= this.corePoolSize) {
                    goto label_7;
                }
                goto label_9;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(i0);
            throw throwable0;
        }
    label_7:
        __monitor_exit(i0);
        return 0;
    label_9:
        if(((int)(v & 0x1FFFFFL)) >= this.maxPoolSize) {
            __monitor_exit(i0);
            return 0;
        }
        try {
            int v2 = ((int)(d.c.get(this) & 0x1FFFFFL)) + 1;
            if(v2 <= 0 || this.workers.get(v2) != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            c0 = new c(this, v2);
            this.workers.setSynchronized(v2, c0);
            if(v2 != ((int)(0x1FFFFFL & atomicLongFieldUpdater0.incrementAndGet(this)))) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(i0);
            throw throwable0;
        }
        __monitor_exit(i0);
        c0.start();
        return v1 + 1;
    label_25:
        __monitor_exit(i0);
        return -1;
    }

    public final int availableCpuPermits(long v) {
        return (int)((v & 0x7FFFFC0000000000L) >> 42);
    }

    public final boolean b(long v) {
        if(B.coerceAtLeast(((int)(0x1FFFFFL & v)) - ((int)((v & 0x3FFFFE00000L) >> 21)), 0) < this.corePoolSize) {
            int v1 = this.a();
            if(v1 == 1 && this.corePoolSize > 1) {
                this.a();
            }
            return v1 > 0;
        }
        return false;
    }

    public final boolean c() {
        int v1;
        Object object0;
    alab1:
        while(true) {
            while(true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = d.b;
                long v = atomicLongFieldUpdater0.get(this);
                c c0 = (c)this.workers.get(((int)(0x1FFFFFL & v)));
                if(c0 == null) {
                    c0 = null;
                }
                else {
                    object0 = c0.getNextParkedWorker();
                label_7:
                    N n0 = d.NOT_IN_STACK;
                    if(object0 == n0) {
                        v1 = -1;
                    }
                    else if(object0 == null) {
                        v1 = 0;
                    }
                    else {
                        int v2 = ((c)object0).getIndexInArray();
                        if(v2 == 0) {
                            break alab1;
                        }
                        else {
                            v1 = v2;
                        }
                    }
                    if(v1 >= 0 && atomicLongFieldUpdater0.compareAndSet(this, v, v + 0x200000L & 0xFFFFFFFFFFE00000L | ((long)v1))) {
                        c0.setNextParkedWorker(n0);
                        goto label_21;
                    }
                    break;
                }
            label_21:
                if(c0 == null) {
                    return false;
                }
                if(!c.g.compareAndSet(c0, -1, 0)) {
                    break;
                }
                LockSupport.unpark(c0);
                return true;
            }
        }
        object0 = ((c)object0).getNextParkedWorker();
        goto label_7;
    }

    @Override
    public void close() {
        this.shutdown(10000L);
    }

    public final k createTask(Runnable runnable0, l l0) {
        long v = o.schedulerTimeSource.nanoTime();
        if(runnable0 instanceof k) {
            ((k)runnable0).submissionTime = v;
            ((k)runnable0).taskContext = l0;
            return (k)runnable0;
        }
        return new n(runnable0, v, l0);
    }

    public final void dispatch(Runnable runnable0, l l0, boolean z) {
        b b0 = kotlinx.coroutines.c.access$getTimeSource$p();
        if(b0 != null) {
            b0.trackTask();
        }
        k k0 = this.createTask(runnable0, l0);
        boolean z1 = false;
        boolean z2 = ((m)k0.taskContext).getTaskMode() == 1;
        long v = z2 ? d.c.addAndGet(this, 0x200000L) : 0L;
        Thread thread0 = Thread.currentThread();
        c c0 = null;
        c c1 = thread0 instanceof c ? ((c)thread0) : null;
        if(c1 != null && A.areEqual(c1.f, this)) {
            c0 = c1;
        }
        if(c0 != null && c0.state != CoroutineScheduler.WorkerState.TERMINATED && (((m)k0.taskContext).getTaskMode() != 0 || c0.state != CoroutineScheduler.WorkerState.BLOCKING)) {
            c0.mayHaveLocalTasks = true;
            k0 = c0.localQueue.add(k0, z);
        }
        if(k0 != null && !(((m)k0.taskContext).getTaskMode() == 1 ? this.globalBlockingQueue.addLast(k0) : this.globalCpuQueue.addLast(k0))) {
            throw new RejectedExecutionException(j0.r(new StringBuilder(), this.schedulerName, " was terminated"));
        }
        if(z && c0 != null) {
            z1 = true;
        }
        if(!z2) {
            if(z1) {
                return;
            }
            this.signalCpuWork();
        }
        else if(!z1 && !this.c() && !this.b(v)) {
            this.c();
        }
    }

    public static void dispatch$default(d d0, Runnable runnable0, l l0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            l0 = o.NonBlockingContext;
        }
        if((v & 4) != 0) {
            z = false;
        }
        d0.dispatch(runnable0, l0, z);
    }

    @Override
    public void execute(Runnable runnable0) {
        d.dispatch$default(this, runnable0, null, false, 6, null);
    }

    public final boolean isTerminated() {
        return d.d.get(this) != 0;
    }

    public final boolean parkedWorkersStackPush(c c0) {
        if(c0.getNextParkedWorker() != d.NOT_IN_STACK) {
            return false;
        }
        do {
            long v = d.b.get(this);
            c0.setNextParkedWorker(this.workers.get(((int)(0x1FFFFFL & v))));
        }
        while(!d.b.compareAndSet(this, v, ((long)c0.getIndexInArray()) | v + 0x200000L & 0xFFFFFFFFFFE00000L));
        return true;
    }

    public final void parkedWorkersStackTopUpdate(c c0, int v, int v1) {
        do {
            long v2 = d.b.get(this);
            int v3 = (int)(0x1FFFFFL & v2);
            if(v3 == v) {
                if(v1 == 0) {
                    for(Object object0 = c0.getNextParkedWorker(); true; object0 = ((c)object0).getNextParkedWorker()) {
                        if(object0 == d.NOT_IN_STACK) {
                            v3 = -1;
                            break;
                        }
                        if(object0 == null) {
                            v3 = 0;
                            break;
                        }
                        int v4 = ((c)object0).getIndexInArray();
                        if(v4 != 0) {
                            v3 = v4;
                            break;
                        }
                    }
                }
                else {
                    v3 = v1;
                }
            }
        }
        while(v3 < 0 || !d.b.compareAndSet(this, v2, ((long)v3) | v2 + 0x200000L & 0xFFFFFFFFFFE00000L));
    }

    public final void runSafely(k k0) {
        b b0;
        try {
            k0.run();
            b0 = kotlinx.coroutines.c.access$getTimeSource$p();
        }
        catch(Throwable throwable0) {
            try {
                Thread thread0 = Thread.currentThread();
                thread0.getUncaughtExceptionHandler().uncaughtException(thread0, throwable0);
                b0 = kotlinx.coroutines.c.access$getTimeSource$p();
            }
            catch(Throwable throwable1) {
                b b1 = kotlinx.coroutines.c.access$getTimeSource$p();
                if(b1 != null) {
                    b1.unTrackTask();
                }
                throw throwable1;
            }
            if(b0 != null) {
                b0.unTrackTask();
                return;
            }
            return;
        }
        if(b0 != null) {
            b0.unTrackTask();
        }
    }

    public final void shutdown(long v) {
        k k1;
        if(!d.d.compareAndSet(this, 0, 1)) {
            return;
        }
        Thread thread0 = Thread.currentThread();
        c c0 = null;
        c c1 = thread0 instanceof c ? ((c)thread0) : null;
        if(c1 != null && A.areEqual(c1.f, this)) {
            c0 = c1;
        }
        I i0 = this.workers;
        __monitor_enter(i0);
        try {
            long v1 = d.c.get(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(i0);
            throw throwable0;
        }
        __monitor_exit(i0);
        if(1 <= ((int)(v1 & 0x1FFFFFL))) {
            for(int v2 = 1; true; ++v2) {
                Object object0 = this.workers.get(v2);
                A.checkNotNull(object0);
                c c2 = (c)object0;
                if(c2 != c0) {
                    while(c2.getState() != Thread.State.TERMINATED) {
                        LockSupport.unpark(c2);
                        c2.join(v);
                    }
                    c2.localQueue.offloadAllWorkTo(this.globalBlockingQueue);
                }
                if(v2 == ((int)(v1 & 0x1FFFFFL))) {
                    break;
                }
            }
        }
        this.globalBlockingQueue.close();
        this.globalCpuQueue.close();
        while(true) {
            if(c0 == null) {
                k k2 = (k)this.globalCpuQueue.removeFirstOrNull();
                if(k2 == null) {
                    k1 = (k)this.globalBlockingQueue.removeFirstOrNull();
                    if(k1 != null) {
                        goto label_42;
                    }
                    break;
                }
                else {
                    k1 = k2;
                }
            }
            else {
                k k0 = c0.findTask(true);
                if(k0 != null) {
                    k1 = k0;
                }
            }
        label_42:
            this.runSafely(k1);
        }
        if(c0 != null) {
            c0.tryReleaseCpu(CoroutineScheduler.WorkerState.TERMINATED);
        }
        d.b.set(this, 0L);
        d.c.set(this, 0L);
    }

    public final void signalCpuWork() {
        if(this.c()) {
            return;
        }
        if(this.b(d.c.get(this))) {
            return;
        }
        this.c();
    }

    @Override
    public String toString() {
        ArrayList arrayList0 = new ArrayList();
        int v = this.workers.currentLength();
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        for(int v6 = 1; v6 < v; ++v6) {
            c c0 = (c)this.workers.get(v6);
            if(c0 != null) {
                int v7 = c0.localQueue.getSize$kotlinx_coroutines_core();
                switch(H8.b.$EnumSwitchMapping$0[c0.state.ordinal()]) {
                    case 1: {
                        ++v3;
                        break;
                    }
                    case 2: {
                        ++v2;
                        arrayList0.add(v7 + 'b');
                        break;
                    }
                    case 3: {
                        ++v1;
                        arrayList0.add(v7 + 'c');
                        break;
                    }
                    case 4: {
                        ++v4;
                        if(v7 > 0) {
                            arrayList0.add(v7 + 'd');
                        }
                        break;
                    }
                    case 5: {
                        ++v5;
                    }
                }
            }
        }
        long v8 = d.c.get(this);
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.schedulerName);
        stringBuilder0.append('@');
        stringBuilder0.append(Y.getHexAddress(this));
        stringBuilder0.append("[Pool Size {core = ");
        stringBuilder0.append(this.corePoolSize);
        stringBuilder0.append(", max = ");
        e.D(stringBuilder0, this.maxPoolSize, "}, Worker States {CPU = ", v1, ", blocking = ");
        e.D(stringBuilder0, v2, ", parked = ", v3, ", dormant = ");
        e.D(stringBuilder0, v4, ", terminated = ", v5, "}, running workers queues = ");
        stringBuilder0.append(arrayList0);
        stringBuilder0.append(", global CPU queue size = ");
        stringBuilder0.append(this.globalCpuQueue.getSize());
        stringBuilder0.append(", global blocking queue size = ");
        stringBuilder0.append(this.globalBlockingQueue.getSize());
        stringBuilder0.append(", Control State {created workers= ");
        stringBuilder0.append(((int)(0x1FFFFFL & v8)));
        stringBuilder0.append(", blocking tasks = ");
        stringBuilder0.append(((int)((0x3FFFFE00000L & v8) >> 21)));
        stringBuilder0.append(", CPUs acquired = ");
        stringBuilder0.append(this.corePoolSize - ((int)((0x7FFFFC0000000000L & v8) >> 42)));
        stringBuilder0.append("}]");
        return stringBuilder0.toString();
    }
}

