package b1;

import androidx.glance.appwidget.proto.LayoutProto.NodeIdentity;
import androidx.glance.appwidget.protobuf.e1;

public final class t implements e1 {
    public static final t a;

    static {
        t.a = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return LayoutProto.NodeIdentity.forNumber(v) != null;
    }
}

