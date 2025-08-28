package androidx.datastore.preferences.protobuf;

public final class s {
    public final J a;
    public final byte[] b;

    public s(int v) {
        super();
        byte[] arr_b = new byte[v];
        this.b = arr_b;
        this.a = J.newInstance(arr_b);
    }

    public ByteString build() {
        this.a.checkNoSpaceLeft();
        return new LiteralByteString(this.b);
    }

    public J getCodedOutput() {
        return this.a;
    }
}

