package Vc;

public final class f0 implements g0 {
    public static final int $stable;
    public static final f0 INSTANCE;

    static {
        f0.INSTANCE = new f0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f0;
    }

    @Override
    public int hashCode() {
        return -2022046391;
    }

    @Override
    public String toString() {
        return "Login";
    }
}

