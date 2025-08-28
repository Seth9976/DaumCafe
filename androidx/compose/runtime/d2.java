package androidx.compose.runtime;

import kotlin.jvm.internal.A;

public final class d2 implements M1 {
    public static final d2 INSTANCE;

    static {
        d2.INSTANCE = new d2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.runtime.M1
    public boolean equivalent(Object object0, Object object1) {
        return A.areEqual(object0, object1);
    }

    @Override  // androidx.compose.runtime.M1
    public Object merge(Object object0, Object object1, Object object2) {
        return M1.super.merge(object0, object1, object2);
    }

    @Override
    public String toString() {
        return "StructuralEqualityPolicy";
    }
}

