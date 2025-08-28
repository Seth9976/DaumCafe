package t4;

public final class n1 implements Runnable {
    public final B b;

    public n1(B b0) {
        super();
        this.b = b0;
    }

    @Override
    public final void run() {
        B b0 = this.b;
        b0.m.lock();
        try {
            B.d(b0);
        }
        catch(Throwable throwable0) {
            b0.m.unlock();
            throw throwable0;
        }
        b0.m.unlock();
    }
}

