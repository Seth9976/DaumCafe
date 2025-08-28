package androidx.glance.appwidget.protobuf;

public final class s0 implements e1 {
    public static final s0 a;

    static {
        s0.a = new s0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.forNumber(v) != null;
    }
}

