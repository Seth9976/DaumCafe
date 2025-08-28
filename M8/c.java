package m8;

public final class c extends e {
    public c(int v) {
        super(v, 1);
    }

    public Boolean get(int v) {
        return Boolean.valueOf((v & 1 << this.offset) != 0);
    }

    @Override  // m8.e
    public Object get(int v) {
        return this.get(v);
    }

    // 去混淆评级： 低(20)
    public int toFlags(Boolean boolean0) {
        return boolean0.booleanValue() ? 1 << this.offset : 0;
    }

    @Override  // m8.e
    public int toFlags(Object object0) {
        return this.toFlags(((Boolean)object0));
    }
}

