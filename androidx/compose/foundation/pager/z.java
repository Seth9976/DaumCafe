package androidx.compose.foundation.pager;

public final class z {
    public static final z a;

    static {
        z.a = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final A atMost(int v) {
        if(v < 0) {
            throw new IllegalArgumentException(("pages should be greater than or equal to 0. You have used " + v + '.').toString());
        }
        return new B(v);
    }
}

