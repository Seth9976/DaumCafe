package androidx.glance.appwidget.protobuf;

public final class i0 implements e1 {
    public static final i0 a;

    static {
        i0.a = new i0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.FieldOptions.CType.forNumber(v) != null;
    }
}

