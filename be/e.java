package be;

public final class e extends a {
    public final U7.a e;

    public e(String s, U7.a a0) {
        this.e = a0;
        super(s, false, 2, null);
    }

    @Override  // be.a
    public long runOnce() {
        return ((Number)this.e.invoke()).longValue();
    }
}

