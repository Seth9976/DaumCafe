package H8;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Ref.ObjectRef;

public final class q {
    public final AtomicReferenceArray a;
    public static final AtomicReferenceFieldUpdater b;
    private volatile int blockingTasksInBuffer$volatile;
    public static final AtomicIntegerFieldUpdater c;
    private volatile int consumerIndex$volatile;
    public static final AtomicIntegerFieldUpdater d;
    public static final AtomicIntegerFieldUpdater e;
    private volatile Object lastScheduledTask$volatile;
    private volatile int producerIndex$volatile;

    static {
        q.b = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "lastScheduledTask$volatile");
        q.c = AtomicIntegerFieldUpdater.newUpdater(q.class, "producerIndex$volatile");
        q.d = AtomicIntegerFieldUpdater.newUpdater(q.class, "consumerIndex$volatile");
        q.e = AtomicIntegerFieldUpdater.newUpdater(q.class, "blockingTasksInBuffer$volatile");
    }

    public q() {
        super();
        this.a = new AtomicReferenceArray(0x80);
    }

    public final k a(k k0) {
        AtomicReferenceArray atomicReferenceArray0;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = q.c;
        if(atomicIntegerFieldUpdater0.get(this) - q.d.get(this) == 0x7F) {
            return k0;
        }
        if(((m)k0.taskContext).getTaskMode() == 1) {
            q.e.incrementAndGet(this);
        }
        int v = atomicIntegerFieldUpdater0.get(this);
        while(true) {
            atomicReferenceArray0 = this.a;
            if(atomicReferenceArray0.get(v & 0x7F) == null) {
                break;
            }
            Thread.yield();
        }
        atomicReferenceArray0.lazySet(v & 0x7F, k0);
        atomicIntegerFieldUpdater0.incrementAndGet(this);
        return null;
    }

    public final k add(k k0, boolean z) {
        if(z) {
            return this.a(k0);
        }
        k k1 = (k)q.b.getAndSet(this, k0);
        return k1 == null ? null : this.a(k1);
    }

    public static k add$default(q q0, k k0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return q0.add(k0, z);
    }

    public final k b() {
        k k0;
        int v;
        do {
            do {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = q.d;
                v = atomicIntegerFieldUpdater0.get(this);
                if(v - q.c.get(this) == 0) {
                    return null;
                }
            }
            while(!atomicIntegerFieldUpdater0.compareAndSet(this, v, v + 1));
            k0 = (k)this.a.getAndSet(v & 0x7F, null);
        }
        while(k0 == null);
        if(((m)k0.taskContext).getTaskMode() == 1) {
            q.e.decrementAndGet(this);
        }
        return k0;
    }

    public final k c(boolean z) {
        k k1;
        while(true) {
            boolean z1 = true;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = q.b;
            k k0 = (k)atomicReferenceFieldUpdater0.get(this);
            if(k0 == null) {
                break;
            }
            if(((m)k0.taskContext).getTaskMode() != 1) {
                z1 = false;
            }
            if(z1 != z) {
                break;
            }
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, k0, null)) {
                    return k0;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == k0);
        }
        int v = q.d.get(this);
        int v1 = q.c.get(this);
        do {
            if(v == v1 || z && q.e.get(this) == 0) {
                return null;
            }
            --v1;
            k1 = this.d(v1, z);
        }
        while(k1 == null);
        return k1;
    }

    public final k d(int v, boolean z) {
        boolean z1 = true;
        AtomicReferenceArray atomicReferenceArray0 = this.a;
        k k0 = (k)atomicReferenceArray0.get(v & 0x7F);
        if(k0 != null) {
            if(((m)k0.taskContext).getTaskMode() != 1) {
                z1 = false;
            }
            if(z1 == z) {
                while(true) {
                    if(atomicReferenceArray0.compareAndSet(v & 0x7F, k0, null)) {
                        if(z) {
                            q.e.decrementAndGet(this);
                        }
                        return k0;
                    }
                    if(atomicReferenceArray0.get(v & 0x7F) != k0) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    public final int getSize$kotlinx_coroutines_core() {
        return q.b.get(this) == null ? q.c.get(this) - q.d.get(this) : q.c.get(this) - q.d.get(this) + 1;
    }

    public final void offloadAllWorkTo(g g0) {
        k k0 = (k)q.b.getAndSet(this, null);
        if(k0 != null) {
            g0.addLast(k0);
        }
        k k1;
        while((k1 = this.b()) != null) {
            g0.addLast(k1);
        }
    }

    public final k poll() {
        k k0 = (k)q.b.getAndSet(this, null);
        return k0 == null ? this.b() : k0;
    }

    public final k pollBlocking() {
        return this.c(true);
    }

    public final k pollCpu() {
        return this.c(false);
    }

    public final long trySteal(int v, Ref.ObjectRef ref$ObjectRef0) {
        k k0;
        if(v == 3) {
            k0 = this.b();
            goto label_11;
        }
        int v1 = q.d.get(this);
        int v2 = q.c.get(this);
        while(true) {
            if(v1 != v2 && (v != 1 || q.e.get(this) != 0)) {
                k k1 = this.d(v1, v == 1);
                if(k1 == null) {
                    goto label_27;
                }
                else {
                    k0 = k1;
                }
            }
            else {
                k0 = null;
            }
        label_11:
            if(k0 != null) {
                ref$ObjectRef0.element = k0;
                return -1L;
            }
            while(true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = q.b;
                k k2 = (k)atomicReferenceFieldUpdater0.get(this);
                if(k2 == null || ((((m)k2.taskContext).getTaskMode() == 1 ? 1 : 2) & v) == 0) {
                    break;
                }
                long v3 = o.schedulerTimeSource.nanoTime() - k2.submissionTime;
                long v4 = o.WORK_STEALING_TIME_RESOLUTION_NS;
                if(v3 < v4) {
                    return v4 - v3;
                }
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, k2, null)) {
                        ref$ObjectRef0.element = k2;
                        return -1L;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == k2);
            }
            return -2L;
        label_27:
            ++v1;
        }
    }
}

