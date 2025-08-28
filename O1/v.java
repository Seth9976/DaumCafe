package O1;

public final class v implements Runnable {
    public final int b;
    public final u c;

    public v(int v, u u0) {
        super();
        this.b = v;
        this.c = u0;
    }

    @Override
    public void run() {
        this.c.smoothScrollToPosition(this.b);
    }
}

