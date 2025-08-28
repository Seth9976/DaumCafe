package androidx.datastore.preferences.protobuf;

public final class u0 implements e1 {
    public static final u0 a;

    static {
        u0.a = new u0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.MethodOptions.IdempotencyLevel.forNumber(v) != null;
    }
}

