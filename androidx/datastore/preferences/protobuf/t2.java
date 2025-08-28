package androidx.datastore.preferences.protobuf;

public final class t2 implements u2 {
    public final ByteString a;

    public t2(ByteString byteString0) {
        super();
        this.a = byteString0;
    }

    @Override  // androidx.datastore.preferences.protobuf.u2
    public byte byteAt(int v) {
        return this.a.byteAt(v);
    }

    @Override  // androidx.datastore.preferences.protobuf.u2
    public int size() {
        return this.a.size();
    }
}

