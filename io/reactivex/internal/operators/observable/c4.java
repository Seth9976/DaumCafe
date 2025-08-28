package io.reactivex.internal.operators.observable;

public final class c4 implements Runnable {
    public final long b;
    public final d4 c;

    public c4(long v, d4 d40) {
        super();
        this.b = v;
        this.c = d40;
    }

    @Override
    public void run() {
        d4 d40 = this.c;
        if(d40.e) {
            d40.s = true;
        }
        else {
            d40.d.offer(this);
        }
        if(d40.enter()) {
            d40.G();
        }
    }
}

