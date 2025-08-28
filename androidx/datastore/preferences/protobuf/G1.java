package androidx.datastore.preferences.protobuf;

public interface g1 extends i1 {
    void addInt(int arg1);

    int getInt(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    boolean isModifiable();

    @Override  // androidx.datastore.preferences.protobuf.i1
    void makeImmutable();

    g1 mutableCopyWithCapacity(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    default i1 mutableCopyWithCapacity(int v) {
        return ((Z0)this).mutableCopyWithCapacity(v);
    }

    int setInt(int arg1, int arg2);
}

