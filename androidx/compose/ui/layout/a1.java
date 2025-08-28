package androidx.compose.ui.layout;

import U7.l;
import V7.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.collections.n0;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;

public final class a1 implements a, Collection {
    public static final int $stable = 8;
    public final Set b;

    public a1() {
        this(null, 1, null);
    }

    public a1(Set set0) {
        super();
        this.b = set0;
    }

    public a1(Set set0, int v, s s0) {
        if((v & 1) != 0) {
            set0 = new LinkedHashSet();
        }
        this(set0);
    }

    @Override
    public boolean add(Object object0) {
        return this.add$ui_release(object0);
    }

    public final boolean add$ui_release(Object object0) {
        return this.b.add(object0);
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return this.b.containsAll(collection0);
    }

    public int getSize() {
        return this.b.size();
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.b.iterator();
    }

    @Override
    public final boolean remove(Object object0) {
        return this.b.remove(object0);
    }

    public final boolean removeAll(l l0) {
        return n0.removeAll(this.b, l0);
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        return this.b.remove(collection0);
    }

    @Override
    public boolean removeIf(Predicate predicate0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final boolean retainAll(l l0) {
        return n0.retainAll(this.b, l0);
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        return this.b.retainAll(collection0);
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return r.toArray(this, arr_object);
    }
}

