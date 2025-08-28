package androidx.datastore.preferences.protobuf;

public final class a0 implements e1 {
    public static final a0 a;

    static {
        a0.a = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FeatureSet.RepeatedFieldEncoding.forNumber(v) != null;
    }
}

