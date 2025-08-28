package I2;

public final class s implements Y {
    public final r a;

    public s() {
        super();
        this.a = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // I2.Y
    public X build(h0 h00) {
        return new t(this.a);
    }

    @Override  // I2.Y
    public void teardown() {
    }
}

