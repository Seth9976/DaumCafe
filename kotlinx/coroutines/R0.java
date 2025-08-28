package kotlinx.coroutines;

public final class r0 extends s0 {
    public final Runnable c;

    public r0(long v, Runnable runnable0) {
        super(v);
        this.c = runnable0;
    }

    @Override
    public void run() {
        this.c.run();
    }

    @Override  // kotlinx.coroutines.s0
    public String toString() {
        return super.toString() + this.c;
    }
}

