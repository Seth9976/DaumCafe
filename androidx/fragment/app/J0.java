package androidx.fragment.app;

public final class j0 implements Runnable {
    public final A0 b;

    public j0(A0 a00) {
        super();
        this.b = a00;
    }

    @Override
    public void run() {
        this.b.y(true);
    }
}

