package androidx.glance.appwidget.protobuf;

public final class k0 implements e1 {
    public static final k0 a;

    static {
        k0.a = new k0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FieldOptions.JSType.forNumber(v) != null;
    }
}

