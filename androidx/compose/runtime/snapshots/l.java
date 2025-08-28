package androidx.compose.runtime.snapshots;

import V7.c;
import java.util.Iterator;
import java.util.Map.Entry;

public final class L extends J implements c, Iterator {
    public L(B b0, Iterator iterator0) {
        super(b0, iterator0);
    }

    @Override
    public Object next() {
        Map.Entry map$Entry0 = this.f;
        if(map$Entry0 == null) {
            throw new IllegalStateException();
        }
        this.a();
        return map$Entry0.getValue();
    }
}

