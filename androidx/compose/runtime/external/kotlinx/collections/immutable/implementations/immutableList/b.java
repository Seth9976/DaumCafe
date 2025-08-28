package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import java.util.NoSuchElementException;

public final class b extends a {
    public static final int $stable = 8;
    public final Object[] d;

    public b(Object[] arr_object, int v, int v1) {
        super(v, v1);
        this.d = arr_object;
    }

    @Override  // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.a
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

