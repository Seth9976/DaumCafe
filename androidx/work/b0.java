package androidx.work;

public final class b0 implements Runnable {
    public final Worker b;

    public b0(Worker worker0) {
        super();
        this.b = worker0;
    }

    @Override
    public void run() {
        Worker worker0;
        try {
            worker0 = this.b;
            w w0 = worker0.doWork();
            worker0.b.set(w0);
        }
        catch(Throwable throwable0) {
            worker0.b.setException(throwable0);
        }
    }
}

