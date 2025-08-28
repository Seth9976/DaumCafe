package I;

import V7.a;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public abstract class x implements a, Iterator {
    public static final int $stable = 8;
    public Object[] b;
    public int c;
    public int d;

    public x() {
        super();
        this.b = w.Companion.getEMPTY$runtime_release().getBuffer$runtime_release();
    }

    public final Object currentKey() {
        this.hasNextKey();
        return this.b[this.d];
    }

    public final w currentNode() {
        this.hasNextNode();
        Object object0 = this.b[this.d];
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (w)object0;
    }

    @Override
    public boolean hasNext() {
        return this.hasNextKey();
    }

    public final boolean hasNextKey() {
        return this.d < this.c;
    }

    public final boolean hasNextNode() {
        return this.d < this.b.length;
    }

    public final void moveToNextKey() {
        this.hasNextKey();
        this.d += 2;
    }

    public final void moveToNextNode() {
        this.hasNextNode();
        ++this.d;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void reset(Object[] arr_object, int v) {
        this.reset(arr_object, v, 0);
    }

    public final void reset(Object[] arr_object, int v, int v1) {
        this.b = arr_object;
        this.c = v;
        this.d = v1;
    }
}

