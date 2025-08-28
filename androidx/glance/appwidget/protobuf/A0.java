package androidx.glance.appwidget.protobuf;

public final class a0 implements e1 {
    public static final a0 a;

    static {
        a0.a = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FeatureSet.RepeatedFieldEncoding.forNumber(v) != null;
    }
}

