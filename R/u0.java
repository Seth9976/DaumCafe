package r;

public final class U0 implements Runnable {
    public final Z0 b;

    public U0(Z0 z00) {
        super();
        this.b = z00;
    }

    @Override
    public void run() {
        this.b.clearListSelection();
    }
}

