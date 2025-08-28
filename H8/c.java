package H8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.internal.I;
import kotlinx.coroutines.scheduling.CoroutineScheduler.WorkerState;

public final class c extends Thread {
    public final Ref.ObjectRef b;
    public long c;
    public long d;
    public int e;
    public final d f;
    public static final AtomicIntegerFieldUpdater g;
    private volatile int indexInArray;
    public final q localQueue;
    public boolean mayHaveLocalTasks;
    private volatile Object nextParkedWorker;
    public CoroutineScheduler.WorkerState state;
    private volatile int workerCtl$volatile;

    static {
        c.g = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
    }

    public c(d d0, int v) {
        this.f = d0;
        super();
        this.setDaemon(true);
        this.setContextClassLoader(d0.getClass().getClassLoader());
        this.localQueue = new q();
        this.b = new Ref.ObjectRef();
        this.state = CoroutineScheduler.WorkerState.DORMANT;
        this.nextParkedWorker = d.NOT_IN_STACK;
        this.e = ((int)System.nanoTime()) == 0 ? 42 : ((int)System.nanoTime());
        this.setIndexInArray(v);
    }

    public final k a() {
        int v = this.nextInt(2);
        d d0 = this.f;
        if(v == 0) {
            k k0 = (k)d0.globalCpuQueue.removeFirstOrNull();
            return k0 == null ? ((k)d0.globalBlockingQueue.removeFirstOrNull()) : k0;
        }
        k k1 = (k)d0.globalBlockingQueue.removeFirstOrNull();
        return k1 == null ? ((k)d0.globalCpuQueue.removeFirstOrNull()) : k1;
    }

    public final k b(int v) {
        d d0 = this.f;
        long v1 = d.access$getControlState$volatile$FU().get(d0);
        if(((int)(v1 & 0x1FFFFFL)) < 2) {
            return null;
        }
        int v2 = this.nextInt(((int)(v1 & 0x1FFFFFL)));
        long v4 = 0x7FFFFFFFFFFFFFFFL;
        for(int v3 = 0; v3 < ((int)(v1 & 0x1FFFFFL)); ++v3) {
            ++v2;
            v2 = v2 <= ((int)(v1 & 0x1FFFFFL)) ? v2 + 1 : 1;
            c c0 = (c)d0.workers.get(v2);
            if(c0 != null && c0 != this) {
                Ref.ObjectRef ref$ObjectRef0 = this.b;
                long v5 = c0.localQueue.trySteal(v, ref$ObjectRef0);
                if(v5 == -1L) {
                    k k0 = (k)ref$ObjectRef0.element;
                    ref$ObjectRef0.element = null;
                    return k0;
                }
                if(v5 > 0L) {
                    v4 = Math.min(v4, v5);
                }
            }
        }
        if(v4 == 0x7FFFFFFFFFFFFFFFL) {
            v4 = 0L;
        }
        this.d = v4;
        return null;
    }

    public final k findTask(boolean z) {
        k k1;
        boolean z1 = true;
        d d0 = this.f;
        if(this.state != CoroutineScheduler.WorkerState.CPU_ACQUIRED) {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = d.access$getControlState$volatile$FU();
            do {
                d d1 = this.f;
                long v = atomicLongFieldUpdater0.get(d1);
                if(((int)((0x7FFFFC0000000000L & v) >> 42)) == 0) {
                    k k0 = this.localQueue.pollBlocking();
                    if(k0 == null) {
                        k0 = (k)d0.globalBlockingQueue.removeFirstOrNull();
                        return k0 == null ? this.b(1) : k0;
                    }
                    return k0;
                }
            }
            while(!d.access$getControlState$volatile$FU().compareAndSet(d1, v, v - 0x40000000000L));
            this.state = CoroutineScheduler.WorkerState.CPU_ACQUIRED;
        }
        if(z) {
            if(this.nextInt(d0.corePoolSize * 2) == 0) {
                k1 = this.a();
                if(k1 == null) {
                label_20:
                    k1 = this.localQueue.poll();
                    if(k1 == null) {
                        if(!z1) {
                            k1 = this.a();
                            return k1 == null ? this.b(3) : k1;
                        }
                        return this.b(3);
                    }
                }
            }
            else {
                z1 = false;
                goto label_20;
            }
            return k1;
        }
        k1 = this.a();
        return k1 == null ? this.b(3) : k1;
    }

    public final int getIndexInArray() {
        return this.indexInArray;
    }

    public final Object getNextParkedWorker() {
        return this.nextParkedWorker;
    }

    public final d getScheduler() {
        return this.f;
    }

    public final boolean isIo() {
        return this.state == CoroutineScheduler.WorkerState.BLOCKING;
    }

    public final int nextInt(int v) {
        int v1 = this.e ^ this.e << 13;
        int v2 = v1 ^ v1 >> 17;
        int v3 = v2 ^ v2 << 5;
        this.e = v3;
        return (v - 1 & v) == 0 ? v3 & v - 1 : (v3 & 0x7FFFFFFF) % v;
    }

    @Override
    public void run() {
        d d0;
        boolean z;
        do {
            do {
                z = false;
            label_1:
                if(this.f.isTerminated()) {
                    this.tryReleaseCpu(CoroutineScheduler.WorkerState.TERMINATED);
                    return;
                }
                CoroutineScheduler.WorkerState coroutineScheduler$WorkerState0 = CoroutineScheduler.WorkerState.TERMINATED;
                if(this.state == coroutineScheduler$WorkerState0) {
                    this.tryReleaseCpu(CoroutineScheduler.WorkerState.TERMINATED);
                    return;
                }
                k k0 = this.findTask(this.mayHaveLocalTasks);
                if(k0 == null) {
                    goto label_21;
                }
                this.d = 0L;
                int v = ((m)k0.taskContext).getTaskMode();
                this.c = 0L;
                if(this.state == CoroutineScheduler.WorkerState.PARKING) {
                    this.state = CoroutineScheduler.WorkerState.BLOCKING;
                }
                d0 = this.f;
                if(v != 0 && this.tryReleaseCpu(CoroutineScheduler.WorkerState.BLOCKING)) {
                    d0.signalCpuWork();
                }
                d0.runSafely(k0);
            }
            while(v == 0);
            d.access$getControlState$volatile$FU().addAndGet(d0, 0xFFFFFFFFFFE00000L);
        }
        while(this.state == coroutineScheduler$WorkerState0);
        this.state = CoroutineScheduler.WorkerState.DORMANT;
        z = false;
        goto label_1;
    label_21:
        this.mayHaveLocalTasks = false;
        if(Long.compare(this.d, 0L) == 0) {
            if(this.nextParkedWorker == d.NOT_IN_STACK) {
                this.f.parkedWorkersStackPush(this);
            }
            else {
                c.g.set(this, -1);
                while(this.nextParkedWorker != d.NOT_IN_STACK && c.g.get(this) == -1 && !this.f.isTerminated()) {
                    CoroutineScheduler.WorkerState coroutineScheduler$WorkerState1 = CoroutineScheduler.WorkerState.TERMINATED;
                    if(this.state == coroutineScheduler$WorkerState1) {
                        break;
                    }
                    this.tryReleaseCpu(CoroutineScheduler.WorkerState.PARKING);
                    Thread.interrupted();
                    if(this.c == 0L) {
                        this.c = System.nanoTime() + this.f.idleWorkerKeepAliveNs;
                    }
                    LockSupport.parkNanos(this.f.idleWorkerKeepAliveNs);
                    if(System.nanoTime() - this.c >= 0L) {
                        this.c = 0L;
                        d d1 = this.f;
                        I i0 = d1.workers;
                        __monitor_enter(i0);
                        try {
                            if(!d1.isTerminated()) {
                                if(((int)(d.access$getControlState$volatile$FU().get(d1) & 0x1FFFFFL)) <= d1.corePoolSize) {
                                }
                                else if(c.g.compareAndSet(this, -1, 1)) {
                                    int v1 = this.indexInArray;
                                    this.setIndexInArray(0);
                                    d1.parkedWorkersStackTopUpdate(this, v1, 0);
                                    int v2 = (int)(d.access$getControlState$volatile$FU().getAndDecrement(d1) & 0x1FFFFFL);
                                    if(v2 != v1) {
                                        Object object0 = d1.workers.get(v2);
                                        A.checkNotNull(object0);
                                        d1.workers.setSynchronized(v1, ((c)object0));
                                        ((c)object0).setIndexInArray(v1);
                                        d1.parkedWorkersStackTopUpdate(((c)object0), v2, v1);
                                    }
                                    d1.workers.setSynchronized(v2, null);
                                    goto label_67;
                                }
                                else {
                                    goto label_70;
                                }
                                goto label_72;
                            }
                            goto label_74;
                        }
                        catch(Throwable throwable0) {
                        }
                        __monitor_exit(i0);
                        throw throwable0;
                    label_67:
                        __monitor_exit(i0);
                        this.state = coroutineScheduler$WorkerState1;
                        continue;
                    label_70:
                        __monitor_exit(i0);
                        continue;
                    label_72:
                        __monitor_exit(i0);
                        continue;
                    label_74:
                        __monitor_exit(i0);
                    }
                }
            }
        }
        else if(z) {
            this.tryReleaseCpu(CoroutineScheduler.WorkerState.PARKING);
            Thread.interrupted();
            LockSupport.parkNanos(this.d);
            this.d = 0L;
            z = false;
        }
        else {
            z = true;
        }
        goto label_1;
    }

    public final long runSingleTask() {
        k k0;
        boolean z = this.state == CoroutineScheduler.WorkerState.CPU_ACQUIRED;
        d d0 = this.f;
        if(z) {
            k0 = this.localQueue.pollCpu();
            if(k0 == null) {
                k0 = (k)d0.globalBlockingQueue.removeFirstOrNull();
                if(k0 == null) {
                    k0 = this.b(2);
                }
            }
        }
        else {
            k k1 = this.localQueue.pollBlocking();
            if(k1 == null) {
                k1 = (k)d0.globalBlockingQueue.removeFirstOrNull();
                k0 = k1 == null ? this.b(1) : k1;
            }
            else {
                k0 = k1;
            }
        }
        if(k0 == null) {
            return this.d == 0L ? -1L : this.d;
        }
        d0.runSafely(k0);
        if(!z) {
            d.access$getControlState$volatile$FU().addAndGet(d0, 0xFFFFFFFFFFE00000L);
        }
        return 0L;
    }

    public final void setIndexInArray(int v) {
        this.setName(this.f.schedulerName + "-worker-" + (v == 0 ? "TERMINATED" : String.valueOf(v)));
        this.indexInArray = v;
    }

    public final void setNextParkedWorker(Object object0) {
        this.nextParkedWorker = object0;
    }

    public final boolean tryReleaseCpu(CoroutineScheduler.WorkerState coroutineScheduler$WorkerState0) {
        CoroutineScheduler.WorkerState coroutineScheduler$WorkerState1 = this.state;
        boolean z = coroutineScheduler$WorkerState1 == CoroutineScheduler.WorkerState.CPU_ACQUIRED;
        if(z) {
            d.access$getControlState$volatile$FU().addAndGet(this.f, 0x40000000000L);
        }
        if(coroutineScheduler$WorkerState1 != coroutineScheduler$WorkerState0) {
            this.state = coroutineScheduler$WorkerState0;
        }
        return z;
    }
}

