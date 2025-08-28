package androidx.glance.appwidget.protobuf;

public final class e0 implements e1 {
    public static final e0 a;

    static {
        e0.a = new e0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FieldDescriptorProto.Label.forNumber(v) != null;
    }
}

