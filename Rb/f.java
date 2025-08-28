package rb;

public final class f extends g {
    public static final int $stable;
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f(null);  // 初始化器: Lrb/g;-><init>(Lkotlin/jvm/internal/s;)V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof f;
    }

    @Override
    public int hashCode() {
        return 0x6DA12C1F;
    }

    @Override
    public String toString() {
        return "ToggleDoNotOpen";
    }
}

