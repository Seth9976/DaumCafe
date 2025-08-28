package M5;

public abstract class a1 {
    public a1() {
        super();
    }

    public static Z0 builder() {
        return new c0();  // 初始化器: LM5/Z0;-><init>()V
    }

    public abstract long getBaseAddress();

    public abstract String getName();

    public abstract long getSize();

    public abstract String getUuid();

    public byte[] getUuidUtf8Bytes() {
        String s = this.getUuid();
        return s == null ? null : s.getBytes(F1.a);
    }
}

