package androidx.datastore.preferences.protobuf;

public final class q0 implements e1 {
    public static final q0 a;

    static {
        q0.a = new q0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FileOptions.OptimizeMode.forNumber(v) != null;
    }
}

