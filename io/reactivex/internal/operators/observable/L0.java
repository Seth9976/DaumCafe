package io.reactivex.internal.operators.observable;

public final class l0 implements Runnable {
    public final Object b;
    public final m0 c;

    public l0(m0 m00, Object object0) {
        super();
        this.c = m00;
        this.b = object0;
    }

    @Override
    public void run() {
        this.c.b.onNext(this.b);
    }
}

