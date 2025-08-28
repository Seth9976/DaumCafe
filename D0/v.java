package D0;

public final class v implements Runnable {
    public final l b;
    public final Object c;

    public v(l l0, Object object0) {
        super();
        this.b = l0;
        this.c = object0;
    }

    @Override
    public void run() {
        this.b.accept(this.c);
    }
}

