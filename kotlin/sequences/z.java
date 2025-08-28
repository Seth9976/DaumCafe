package kotlin.sequences;

import java.util.Iterator;

public final class z implements t {
    public final Iterator a;

    public z(Iterator iterator0) {
        this.a = iterator0;
        super();
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return this.a;
    }
}

