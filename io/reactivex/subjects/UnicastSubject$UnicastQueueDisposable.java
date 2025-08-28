package io.reactivex.subjects;

import io.reactivex.internal.observers.BasicIntQueueDisposable;

final class UnicastSubject.UnicastQueueDisposable extends BasicIntQueueDisposable {
    private static final long serialVersionUID = 0x6E022E8B5B1C1E37L;

    public UnicastSubject.UnicastQueueDisposable(l l0) {
        l.this = l0;
        super();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void clear() {
        l.this.b.clear();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void dispose() {
        if(!l.this.f) {
            l.this.f = true;
            l.this.d();
            l.this.c.lazySet(null);
            if(l.this.j.getAndIncrement() == 0) {
                l.this.c.lazySet(null);
                l l0 = l.this;
                if(!l0.k) {
                    l0.b.clear();
                }
            }
        }
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isDisposed() {
        return l.this.f;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isEmpty() {
        return l.this.b.isEmpty();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public Object poll() {
        return l.this.b.poll();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public int requestFusion(int v) {
        if((v & 2) != 0) {
            l.this.k = true;
            return 2;
        }
        return 0;
    }
}

