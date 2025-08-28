package od;

public final class e implements l {
    public static final int $stable;
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof e;
    }

    @Override
    public int hashCode() {
        return 0x40CBFF0E;
    }

    @Override
    public String toString() {
        return "Comment";
    }
}

