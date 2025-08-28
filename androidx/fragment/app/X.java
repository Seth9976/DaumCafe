package androidx.fragment.app;

public final class x implements Runnable {
    public final J b;

    public x(J j0) {
        super();
        this.b = j0;
    }

    @Override
    public void run() {
        this.b.startPostponedEnterTransition();
    }
}

