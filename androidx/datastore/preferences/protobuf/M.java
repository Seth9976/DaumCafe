package androidx.datastore.preferences.protobuf;

import java.util.NoSuchElementException;

public final class m extends o {
    public int b;
    public final int c;
    public final ByteString d;

    public m(ByteString byteString0) {
        super();
        this.d = byteString0;
        this.b = 0;
        this.c = byteString0.size();
    }

    @Override
    public boolean hasNext() {
        return this.b < this.c;
    }

    @Override  // androidx.datastore.preferences.protobuf.o
    public byte nextByte() {
        int v = this.b;
        if(v >= this.c) {
            throw new NoSuchElementException();
        }
        this.b = v + 1;
        return this.d.internalByteAt(v);
    }
}

