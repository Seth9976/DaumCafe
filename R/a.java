package r;

public final class a implements Runnable {
    public final c b;

    public a(c c0) {
        super();
        this.b = c0;
    }

    @Override
    public void run() {
        this.b.showOverflowMenu();
    }
}

