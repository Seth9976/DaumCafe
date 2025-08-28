package v;

public final class p implements Runnable {
    public final int b;
    public final CharSequence c;
    public final z d;

    public p(z z0, int v, CharSequence charSequence0) {
        super();
        this.d = z0;
        this.b = v;
        this.c = charSequence0;
    }

    @Override
    public void run() {
        this.d.k(this.b, this.c);
    }
}

