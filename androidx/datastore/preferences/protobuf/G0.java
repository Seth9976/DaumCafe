package androidx.datastore.preferences.protobuf;

public final class g0 implements e1 {
    public static final g0 a;

    static {
        g0.a = new g0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FieldDescriptorProto.Type.forNumber(v) != null;
    }
}

