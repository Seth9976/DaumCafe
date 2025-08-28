package m6;

public abstract class c {
    public static volatile b a;

    static {
        c.a = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static a factory() {
        return c.a;
    }
}

