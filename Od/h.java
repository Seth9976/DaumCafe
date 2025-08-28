package od;

public final class h implements l {
    public static final int $stable;
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof h;
    }

    @Override
    public int hashCode() {
        return 0xAABB8106;
    }

    @Override
    public String toString() {
        return "More";
    }
}

