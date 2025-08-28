package androidx.datastore.preferences.protobuf;

public final class k0 implements e1 {
    public static final k0 a;

    static {
        k0.a = new k0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FieldOptions.JSType.forNumber(v) != null;
    }
}

