package androidx.core.util;

import Z7.i;
import Z7.j;
import android.util.Range;

public final class o implements j {
    public final Range b;

    public o(Range range0) {
        super();
        this.b = range0;
    }

    @Override  // Z7.j
    public boolean contains(Comparable comparable0) {
        return i.contains(this, comparable0);
    }

    @Override  // Z7.j
    public Comparable getEndInclusive() {
        return this.b.getUpper();
    }

    @Override  // Z7.j
    public Comparable getStart() {
        return this.b.getLower();
    }

    @Override  // Z7.j
    public boolean isEmpty() {
        return i.isEmpty(this);
    }
}

