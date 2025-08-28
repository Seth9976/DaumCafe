package androidx.datastore.preferences.protobuf;

import java.util.NoSuchElementException;

public final class b2 extends o {
    public final d2 b;
    public r c;

    public b2(RopeByteString ropeByteString0) {
        super();
        d2 d20 = new d2(ropeByteString0);
        this.b = d20;
        this.c = d20.hasNext() ? d20.next().iterator() : null;
    }

    @Override
    public boolean hasNext() {
        return this.c != null;
    }

    @Override  // androidx.datastore.preferences.protobuf.o
    public byte nextByte() {
        r r0 = this.c;
        if(r0 == null) {
            throw new NoSuchElementException();
        }
        byte b = r0.nextByte();
        if(!this.c.hasNext()) {
            this.c = this.b.hasNext() ? this.b.next().iterator() : null;
        }
        return b;
    }
}

