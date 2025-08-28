package kotlin;

public final class L {
    public static final L INSTANCE;

    static {
        L.INSTANCE = new L();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public String toString() {
        return "kotlin.Unit";
    }
}

