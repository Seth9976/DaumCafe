package androidx.compose.runtime;

public final class m1 implements M1 {
    public static final m1 INSTANCE;

    static {
        m1.INSTANCE = new m1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.runtime.M1
    public boolean equivalent(Object object0, Object object1) {
        return object0 == object1;
    }

    @Override  // androidx.compose.runtime.M1
    public Object merge(Object object0, Object object1, Object object2) {
        return M1.super.merge(object0, object1, object2);
    }

    @Override
    public String toString() {
        return "ReferentialEqualityPolicy";
    }
}

