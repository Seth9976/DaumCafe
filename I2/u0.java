package I2;

public final class u0 implements Y {
    public static final u0 a;

    static {
        u0.a = new u0();
    }

    @Deprecated
    public u0() {
        super();
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return w0.getInstance();
    }

    public static u0 getInstance() {
        return u0.a;
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

