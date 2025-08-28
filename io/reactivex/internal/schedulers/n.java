package io.reactivex.internal.schedulers;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.L;

public final class n extends L implements Runnable {
    public final a b;
    public final m c;
    public final o d;
    public final AtomicBoolean e;

    public n(m m0) {
        super();
        o o1;
        o o0;
        this.e = new AtomicBoolean();
        this.c = m0;
        this.b = new a();
        a a0 = m0.d;
        if(a0.isDisposed()) {
            o0 = p.j;
        }
        else {
            do {
                ConcurrentLinkedQueue concurrentLinkedQueue0 = m0.c;
                if(concurrentLinkedQueue0.isEmpty()) {
                    goto label_14;
                }
                o1 = (o)concurrentLinkedQueue0.poll();
            }
            while(o1 == null);
            o o2 = o1;
            o0 = o2;
            this.d = o0;
            return;
        label_14:
            o2 = new o(m0.g);
            a0.add(o2);
            o0 = o2;
        }
        this.d = o0;
    }

    @Override  // v7.L
    public void dispose() {
        if(this.e.compareAndSet(false, true)) {
            this.b.dispose();
            if(p.k) {
                this.d.scheduleActual(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            this.c.getClass();
            this.d.setExpirationTime(System.nanoTime() + this.c.b);
            this.c.c.offer(this.d);
        }
    }

    @Override  // v7.L
    public boolean isDisposed() {
        return this.e.get();
    }

    @Override
    public void run() {
        this.c.getClass();
        this.d.setExpirationTime(System.nanoTime() + this.c.b);
        this.c.c.offer(this.d);
    }

    @Override  // v7.L
    public b schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return this.b.isDisposed() ? EmptyDisposable.INSTANCE : this.d.scheduleActual(runnable0, v, timeUnit0, this.b);
    }
}

