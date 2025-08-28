package Vc;

public final class c0 implements g0 {
    public static final int $stable;
    public static final c0 INSTANCE;

    static {
        c0.INSTANCE = new c0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof c0;
    }

    @Override
    public int hashCode() {
        return 0xEB84D6F9;
    }

    @Override
    public String toString() {
        return "DeleteAppHomeMigration";
    }
}

