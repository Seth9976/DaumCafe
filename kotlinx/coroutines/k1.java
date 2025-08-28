package kotlinx.coroutines;

public final class k1 implements Runnable {
    public final L b;
    public final r c;

    public k1(L l0, r r0) {
        super();
        this.b = l0;
        this.c = r0;
    }

    @Override
    public void run() {
        this.c.resumeUndispatched(this.b, kotlin.L.INSTANCE);
    }
}

