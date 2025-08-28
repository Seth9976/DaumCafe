package od;

public final class i implements l {
    public static final int $stable;
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof i;
    }

    @Override
    public int hashCode() {
        return 0xACEF965C;
    }

    @Override
    public String toString() {
        return "Quick";
    }
}

