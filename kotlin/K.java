package kotlin;

public final class k {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final j get() {
        return new j(2, 2, 0);
    }
}

