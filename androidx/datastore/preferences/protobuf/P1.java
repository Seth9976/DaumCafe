package androidx.datastore.preferences.protobuf;

public final class p1 extends q1 {
    public final J1 e;

    public p1(J1 j10, A0 a00, ByteString byteString0) {
        super(a00, byteString0);
        this.e = j10;
    }

    @Override  // androidx.datastore.preferences.protobuf.q1
    public boolean containsDefaultInstance() {
        return super.containsDefaultInstance() || this.c == this.e;
    }

    @Override  // androidx.datastore.preferences.protobuf.q1
    public boolean equals(Object object0) {
        return this.getValue().equals(object0);
    }

    public J1 getValue() {
        return this.getValue(this.e);
    }

    @Override  // androidx.datastore.preferences.protobuf.q1
    public int hashCode() {
        return this.getValue().hashCode();
    }

    @Override
    public String toString() {
        return this.getValue().toString();
    }
}

