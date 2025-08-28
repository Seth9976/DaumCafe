package androidx.fragment.app;

public final class q implements Runnable {
    public final v b;

    public q(v v0) {
        super();
        this.b = v0;
    }

    @Override
    public void run() {
        v.access$100(this.b).onDismiss(v.access$000(this.b));
    }
}

