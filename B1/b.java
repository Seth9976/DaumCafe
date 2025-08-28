package b1;

import androidx.glance.appwidget.proto.LayoutProto.ContentScale;
import androidx.glance.appwidget.protobuf.c1;
import androidx.glance.appwidget.protobuf.d1;

public final class b implements d1 {
    public LayoutProto.ContentScale findValueByNumber(int v) {
        return LayoutProto.ContentScale.forNumber(v);
    }

    @Override  // androidx.glance.appwidget.protobuf.d1
    public c1 findValueByNumber(int v) {
        return this.findValueByNumber(v);
    }
}

