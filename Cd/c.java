package cd;

public final class c implements l {
    public static final int $stable;
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof c;
    }

    @Override  // cd.l
    public String getContentType() {
        return l.super.getContentType();
    }

    @Override
    public int hashCode() {
        return 0xA6DD200;
    }

    @Override
    public String toString() {
        return "InitPlaceHolder";
    }
}

