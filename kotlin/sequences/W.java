package kotlin.sequences;

import U7.p;
import java.util.Iterator;

public final class w implements t {
    public final p a;

    public w(p p0) {
        this.a = p0;
        super();
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        return x.iterator(this.a);
    }
}

