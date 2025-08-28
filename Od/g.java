package od;

public final class g implements l {
    public static final int $stable;
    public static final g INSTANCE;

    static {
        g.INSTANCE = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof g;
    }

    @Override
    public int hashCode() {
        return 0x40FB7E69;
    }

    @Override
    public String toString() {
        return "CopyUrl";
    }
}

