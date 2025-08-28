package androidx.work;

import androidx.work.impl.utils.futures.i;

public final class c0 implements Runnable {
    public final i b;
    public final Worker c;

    public c0(Worker worker0, i i0) {
        super();
        this.c = worker0;
        this.b = i0;
    }

    @Override
    public void run() {
        i i0;
        try {
            i0 = this.b;
            i0.set(this.c.getForegroundInfo());
        }
        catch(Throwable throwable0) {
            i0.setException(throwable0);
        }
    }
}

