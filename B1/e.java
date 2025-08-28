package b1;

import androidx.glance.appwidget.proto.LayoutProto.DimensionType;
import androidx.glance.appwidget.protobuf.e1;

public final class e implements e1 {
    public static final e a;

    static {
        e.a = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return LayoutProto.DimensionType.forNumber(v) != null;
    }
}

