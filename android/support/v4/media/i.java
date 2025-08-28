package android.support.v4.media;

public final class i implements Runnable {
    public final g b;
    public final String c;

    public i(String s, g g0) {
        super();
        this.b = g0;
        this.c = s;
    }

    @Override
    public void run() {
        this.b.onError(this.c);
    }
}

