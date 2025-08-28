package id;

public final class c implements h {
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

    @Override
    public int hashCode() {
        return 122059373;
    }

    @Override
    public String toString() {
        return "CommentWrite";
    }
}

