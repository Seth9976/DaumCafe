package androidx.glance.appwidget.protobuf;

public final class x2 extends v2 {
    @Override  // androidx.glance.appwidget.protobuf.v2
    public final w2 a(Object object0) {
        w2 w20 = ((Y0)object0).unknownFields;
        if(w20 == w2.getDefaultInstance()) {
            w20 = w2.b();
            ((Y0)object0).unknownFields = w20;
        }
        return w20;
    }

    @Override  // androidx.glance.appwidget.protobuf.v2
    public final void b(Object object0) {
        ((Y0)object0).unknownFields.makeImmutable();
    }

    @Override  // androidx.glance.appwidget.protobuf.v2
    public final void d(Object object0, Object object1) {
        ((Y0)object0).unknownFields = (w2)object1;
    }
}

