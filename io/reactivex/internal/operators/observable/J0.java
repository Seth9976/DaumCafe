package io.reactivex.internal.operators.observable;

public final class j0 implements Runnable {
    public final m0 b;

    public j0(m0 m00) {
        super();
        this.b = m00;
    }

    @Override
    public void run() {
        m0 m00;
        try {
            m00 = this.b;
            m00.b.onComplete();
        }
        catch(Throwable throwable0) {
            m00.e.dispose();
            throw throwable0;
        }
        m00.e.dispose();
    }
}

