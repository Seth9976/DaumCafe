package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class x1 implements I0 {
    private volatile int _state$volatile;
    public final N0 b;
    public final Thread c;
    public l0 d;
    public static final AtomicIntegerFieldUpdater e;

    static {
        x1.e = AtomicIntegerFieldUpdater.newUpdater(x1.class, "_state$volatile");
    }

    public x1(N0 n00) {
        super();
        this.b = n00;
        this.c = Thread.currentThread();
    }

    public static void a(int v) {
        throw new IllegalStateException(("Illegal state " + v).toString());
    }

    public final void clearInterrupt() {
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = x1.e;
            int v = atomicIntegerFieldUpdater0.get(this);
            switch(v) {
                case 0: {
                    if(atomicIntegerFieldUpdater0.compareAndSet(this, 0, 1)) {
                        l0 l00 = this.d;
                        if(l00 != null) {
                            l00.dispose();
                        }
                        return;
                    }
                    if(false) {
                        Thread.interrupted();
                        return;
                    }
                    break;
                }
                case 2: {
                    break;
                }
                case 3: {
                    Thread.interrupted();
                    return;
                }
                default: {
                    x1.a(v);
                    throw null;
                }
            }
        }
    }

    @Override  // kotlinx.coroutines.I0
    public void invoke(Throwable throwable0) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0;
        do {
            atomicIntegerFieldUpdater0 = x1.e;
            int v = atomicIntegerFieldUpdater0.get(this);
            if(v != 0) {
                if(v != 1 && v != 2 && v != 3) {
                    x1.a(v);
                    throw null;
                }
                return;
            }
        }
        while(!atomicIntegerFieldUpdater0.compareAndSet(this, 0, 2));
        this.c.interrupt();
        atomicIntegerFieldUpdater0.set(this, 3);
    }

    public final void setup() {
        this.d = Q0.invokeOnCompletion(this.b, true, true, this);
    alab1:
        while(true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = x1.e;
            int v = atomicIntegerFieldUpdater0.get(this);
            switch(v) {
                case 0: {
                    if(!atomicIntegerFieldUpdater0.compareAndSet(this, 0, 0)) {
                        break;
                    }
                    break alab1;
                }
                case 2: 
                case 3: {
                    return;
                }
                default: {
                    x1.a(v);
                    throw null;
                }
            }
        }
    }
}

