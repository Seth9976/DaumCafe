package kotlinx.serialization.descriptors;

import V7.a;
import java.util.Iterator;

public final class v implements a, Iterable {
    public final r b;

    public v(r r0) {
        this.b = r0;
        super();
    }

    @Override
    public Iterator iterator() {
        return new t(this.b);
    }
}

