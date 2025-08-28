package androidx.fragment.app;

public final class z implements Runnable {
    public final J b;

    public z(J j0) {
        super();
        this.b = j0;
    }

    @Override
    public void run() {
        this.b.callStartTransitionListener(false);
    }
}

