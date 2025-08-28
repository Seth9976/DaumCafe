package p9;

public final class f implements h {
    public static final int $stable;
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f;
    }

    @Override
    public int hashCode() {
        return -2052617195;
    }

    @Override
    public String toString() {
        return "Search";
    }
}

