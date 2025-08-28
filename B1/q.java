package b1;

import androidx.glance.appwidget.proto.LayoutProto.LayoutType;
import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;

public final class q implements d1 {
    public LayoutProto.LayoutType findValueByNumber(int v) {
        return LayoutProto.LayoutType.forNumber(v);
    }

    @Override  // androidx.glance.appwidget.protobuf.d1
    public c1 findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

