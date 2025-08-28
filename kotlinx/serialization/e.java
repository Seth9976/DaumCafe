package kotlinx.serialization;

import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.collections.w0;

public final class e implements w0 {
    public final Iterable a;

    public e(Iterable iterable0) {
        this.a = iterable0;
        super();
    }

    @Override  // kotlin.collections.w0
    public Object keyOf(Object object0) {
        return ((b)((Map.Entry)object0).getValue()).getDescriptor().getSerialName();
    }

    @Override  // kotlin.collections.w0
    public Iterator sourceIterator() {
        return this.a.iterator();
    }
}

