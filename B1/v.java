package b1;

import androidx.glance.appwidget.proto.LayoutProto.VerticalAlignment;
import androidx.glance.appwidget.protobuf.e1;

public final class v implements e1 {
    public static final v a;

    static {
        v.a = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return LayoutProto.VerticalAlignment.forNumber(v) != null;
    }
}

