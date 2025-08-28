package io.reactivex.internal.operators.single;

public final class h implements Runnable {
    public final Throwable b;
    public final j c;

    public h(j j0, Throwable throwable0) {
        super();
        this.c = j0;
        this.b = throwable0;
    }

    @Override
    public void run() {
        this.c.c.onError(this.b);
    }
}

