package rb;

public final class b extends g {
    public static final int $stable;
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b(null);  // 初始化器: Lrb/g;-><init>(Lkotlin/jvm/internal/s;)V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof b;
    }

    @Override
    public int hashCode() {
        return 0xE0AEEF99;
    }

    @Override
    public String toString() {
        return "Close";
    }
}

