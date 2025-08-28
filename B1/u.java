package b1;

import androidx.glance.appwidget.proto.LayoutProto.VerticalAlignment;
import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;

public final class u implements d1 {
    public LayoutProto.VerticalAlignment findValueByNumber(int v) {
        return LayoutProto.VerticalAlignment.forNumber(v);
    }

    @Override  // androidx.glance.appwidget.protobuf.d1
    public c1 findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

