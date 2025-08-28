package kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;

public final class b extends a {
    public final Object[] d;

    public b(Object[] arr_object, int v, int v1) {
        A.checkNotNullParameter(arr_object, "buffer");
        super(v, v1);
        this.d = arr_object;
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.a
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        int v = this.getIndex();
        this.setIndex(v + 1);
        return this.d[v];
    }

    @Override
    public Object previous() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.setIndex(this.getIndex() - 1);
        return this.d[this.getIndex()];
    }
}

