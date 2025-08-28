package androidx.glance.appwidget.protobuf;

public final class o0 implements e1 {
    public static final o0 a;

    static {
        o0.a = new o0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FieldOptions.OptionTargetType.forNumber(v) != null;
    }
}

