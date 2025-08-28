package b1;

import androidx.glance.appwidget.proto.LayoutProto.HorizontalAlignment;
import androidx.glance.appwidget.protobuf.e1;

public final class g implements e1 {
    public static final g a;

    static {
        g.a = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return LayoutProto.HorizontalAlignment.forNumber(v) != null;
    }
}

