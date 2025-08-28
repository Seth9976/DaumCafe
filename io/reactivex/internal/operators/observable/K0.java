package io.reactivex.internal.operators.observable;

public final class k0 implements Runnable {
    public final Throwable b;
    public final m0 c;

    public k0(m0 m00, Throwable throwable0) {
        super();
        this.c = m00;
        this.b = throwable0;
    }

    @Override
    public void run() {
        m0 m00;
        try {
            m00 = this.c;
            m00.b.onError(this.b);
        }
        catch(Throwable throwable0) {
            m00.e.dispose();
            throw throwable0;
        }
        m00.e.dispose();
    }
}

