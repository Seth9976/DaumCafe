package be;

public final class d extends a {
    public final U7.a e;

    public d(String s, boolean z, U7.a a0) {
        this.e = a0;
        super(s, z);
    }

    @Override  // be.a
    public long runOnce() {
        this.e.invoke();
        return -1L;
    }
}

