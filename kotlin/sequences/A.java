package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.A;

public final class a implements t {
    public final AtomicReference a;

    public a(t t0) {
        A.checkNotNullParameter(t0, "sequence");
        super();
        this.a = new AtomicReference(t0);
    }

    @Override  // kotlin.sequences.t
    public Iterator iterator() {
        t t0 = (t)this.a.getAndSet(null);
        if(t0 == null) {
            throw new IllegalStateException("This sequence can be consumed only once.");
        }
        return t0.iterator();
    }
}

