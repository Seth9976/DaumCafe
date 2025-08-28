package androidx.datastore.preferences.protobuf;

public final class m1 implements e1 {
    public static final m1 a;

    static {
        m1.a = new m1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.datastore.preferences.protobuf.e1
    public boolean isInRange(int v) {
        return JavaFeaturesProto.JavaFeatures.Utf8Validation.forNumber(v) != null;
    }
}

