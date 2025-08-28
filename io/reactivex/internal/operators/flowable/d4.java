package io.reactivex.internal.operators.flowable;

public final class d4 implements Runnable {
    public final long b;
    public final e4 c;

    public d4(long v, e4 e40) {
        super();
        this.b = v;
        this.c = e40;
    }

    @Override
    public void run() {
        e4 e40 = this.c;
        if(e40.f) {
            e40.t = true;
        }
        else {
            e40.e.offer(this);
        }
        if(e40.enter()) {
            e40.G();
        }
    }
}

