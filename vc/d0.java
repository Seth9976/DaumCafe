package Vc;

public final class d0 implements g0 {
    public static final int $stable;
    public static final d0 INSTANCE;

    static {
        d0.INSTANCE = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof d0;
    }

    @Override
    public int hashCode() {
        return 0x66E9AED0;
    }

    @Override
    public String toString() {
        return "GoSearch";
    }
}

