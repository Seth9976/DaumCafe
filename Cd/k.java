package cd;

public final class k implements l {
    public static final int $stable;
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof k;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    @Override
    public int hashCode() {
        return 0x9080E7;
    }

    @Override
    public String toString() {
        return "Unknown";
    }
}

