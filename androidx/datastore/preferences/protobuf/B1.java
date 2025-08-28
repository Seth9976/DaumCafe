package androidx.datastore.preferences.protobuf;

public interface b1 extends i1 {
    void addDouble(double arg1);

    double getDouble(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    boolean isModifiable();

    @Override  // androidx.datastore.preferences.protobuf.i1
    void makeImmutable();

    b1 mutableCopyWithCapacity(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    default i1 mutableCopyWithCapacity(int v) {
        return ((v0)this).mutableCopyWithCapacity(v);
    }

    double setDouble(int arg1, double arg2);
}

