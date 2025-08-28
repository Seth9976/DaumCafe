package b1;

import androidx.glance.appwidget.proto.LayoutProto.HorizontalAlignment;
import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;

public final class f implements d1 {
    public LayoutProto.HorizontalAlignment findValueByNumber(int v) {
        return LayoutProto.HorizontalAlignment.forNumber(v);
    }

    @Override  // androidx.glance.appwidget.protobuf.d1
    public c1 findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

