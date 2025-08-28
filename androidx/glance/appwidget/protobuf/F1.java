package androidx.glance.appwidget.protobuf;

public interface f1 extends i1 {
    void addFloat(float arg1);

    float getFloat(int arg1);

    @Override  // androidx.glance.appwidget.protobuf.i1
    boolean isModifiable();

    @Override  // androidx.glance.appwidget.protobuf.i1
    void makeImmutable();

    f1 mutableCopyWithCapacity(int arg1);

    @Override  // androidx.glance.appwidget.protobuf.i1
    default i1 mutableCopyWithCapacity(int v) {
        return ((Q0)this).mutableCopyWithCapacity(v);
    }

    float setFloat(int arg1, float arg2);
}

