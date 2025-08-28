package androidx.datastore.preferences.protobuf;

public final class m0 implements e1 {
    public static final m0 a;

    static {
        m0.a = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FieldOptions.OptionRetention.forNumber(v) != null;
    }
}

