package b1;

import androidx.glance.appwidget.proto.LayoutProto.LayoutType;
import androidx.glance.appwidget.protobuf.e1;

public final class r implements e1 {
    public static final r a;

    static {
        r.a = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return LayoutProto.LayoutType.forNumber(v) != null;
    }
}

