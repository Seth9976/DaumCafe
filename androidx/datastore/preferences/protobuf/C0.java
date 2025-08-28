package androidx.datastore.preferences.protobuf;

public final class c0 implements e1 {
    public static final c0 a;

    static {
        c0.a = new c0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FeatureSet.Utf8Validation.forNumber(v) != null;
    }
}

