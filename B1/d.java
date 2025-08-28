package b1;

import androidx.glance.appwidget.proto.LayoutProto.DimensionType;
import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;

public final class d implements d1 {
    public LayoutProto.DimensionType findValueByNumber(int v) {
        return LayoutProto.DimensionType.forNumber(v);
    }

    @Override  // androidx.glance.appwidget.protobuf.d1
    public c1 findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

