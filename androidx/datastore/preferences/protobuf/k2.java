package androidx.datastore.preferences.protobuf;

import java.util.Iterator;

public final class k2 extends n2 {
    public final o2 c;

    public k2(o2 o20) {
        this.c = o20;
        super(o20);
    }

    @Override  // androidx.datastore.preferences.protobuf.n2
    public Iterator iterator() {
        return new j2(this.c);
    }
}

