package f4;

public final class e implements Runnable {
    public final int b;
    public final i c;

    public e(i i0, int v) {
        this.b = v;
        this.c = i0;
        super();
    }

    @Override
    public final void run() {
        if(this.b != 0) {
            this.c.hide();
            return;
        }
        this.c.j();
    }
}

