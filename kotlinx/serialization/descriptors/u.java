package kotlinx.serialization.descriptors;

import V7.a;
import java.util.Iterator;

public final class u implements a, Iterable {
    public final r b;

    public u(r r0) {
        this.b = r0;
        super();
    }

    @Override
    public Iterator iterator() {
        return new s(this.b);
    }
}

