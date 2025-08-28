package androidx.datastore.preferences.protobuf;

public interface h1 extends i1 {
    void addLong(long arg1);

    long getLong(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    boolean isModifiable();

    @Override  // androidx.datastore.preferences.protobuf.i1
    void makeImmutable();

    h1 mutableCopyWithCapacity(int arg1);

    @Override  // androidx.datastore.preferences.protobuf.i1
    default i1 mutableCopyWithCapacity(int v) {
        return ((v1)this).mutableCopyWithCapacity(v);
    }

    long setLong(int arg1, long arg2);
}

