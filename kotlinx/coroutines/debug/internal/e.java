package kotlinx.coroutines.debug.internal;

import U7.p;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.collections.q;

public final class e extends q {
    public final p b;
    public final ConcurrentWeakMap c;

    public e(ConcurrentWeakMap concurrentWeakMap0, p p0) {
        this.c = concurrentWeakMap0;
        super();
        this.b = p0;
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        f.access$noImpl();
        throw new KotlinNothingValueException();
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.c.size();
    }

    @Override
    public Iterator iterator() {
        return ((c)ConcurrentWeakMap.d.get(this.c)).keyValueIterator(this.b);
    }
}

