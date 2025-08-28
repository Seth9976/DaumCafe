package androidx.datastore.preferences.protobuf;

public interface a1 extends i1 {
    void addBoolean(boolean arg1);

    boolean getBoolean(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    boolean isModifiable();

    @Override  // androidx.datastore.preferences.protobuf.i1
    void makeImmutable();

    a1 mutableCopyWithCapacity(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    default i1 mutableCopyWithCapacity(int v) {
        return ((j)this).mutableCopyWithCapacity(v);
    }

    boolean setBoolean(int arg1, boolean arg2);
}

