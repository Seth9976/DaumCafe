package Ga;

public final class b implements d {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof b;
    }

    @Override
    public int hashCode() {
        return 0x36450891;
    }

    @Override
    public String toString() {
        return "OpenPopularDrawer";
    }
}

