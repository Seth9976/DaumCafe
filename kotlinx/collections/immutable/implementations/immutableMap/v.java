package kotlinx.collections.immutable.implementations.immutableMap;

import V7.a;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public abstract class v implements a, Iterator {
    public Object[] b;
    public int c;
    public int d;

    public v() {
        super();
        this.b = u.Companion.getEMPTY$kotlinx_collections_immutable().getBuffer$kotlinx_collections_immutable();
    }

    public final Object currentKey() {
        this.hasNextKey();
        return this.b[this.d];
    }

    public final u currentNode() {
        this.hasNextNode();
        Object object0 = this.b[this.d];
        A.checkNotNull(object0, "null cannot be cast to non-null type kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (u)object0;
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
        A.checkNotNullParameter(arr_object, "buffer");
        this.reset(arr_object, v, 0);
    }

    public final void reset(Object[] arr_object, int v, int v1) {
        A.checkNotNullParameter(arr_object, "buffer");
        this.b = arr_object;
        this.c = v;
        this.d = v1;
    }
}

