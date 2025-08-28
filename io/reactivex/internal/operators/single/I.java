package io.reactivex.internal.operators.single;

public final class i implements Runnable {
    public final Object b;
    public final j c;

    public i(j j0, Object object0) {
        super();
        this.c = j0;
        this.b = object0;
    }

    @Override
    public void run() {
        this.c.c.onSuccess(this.b);
    }
}

