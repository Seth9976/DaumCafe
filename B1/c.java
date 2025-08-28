package b1;

import androidx.glance.appwidget.proto.LayoutProto.ContentScale;
import androidx.glance.appwidget.protobuf.e1;

public final class c implements e1 {
    public static final c a;

    static {
        c.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.glance.appwidget.protobuf.e1
    public boolean isInRange(int v) {
        return LayoutProto.ContentScale.forNumber(v) != null;
    }
}

