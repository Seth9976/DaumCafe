package kotlinx.serialization.json;

import V7.a;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;
import kotlinx.serialization.g;

@g(with = f.class)
public final class d extends m implements a, List {
    public static final c Companion;
    public final List b;

    static {
        d.Companion = new c(null);
    }

    public d(List list0) {
        A.checkNotNullParameter(list0, "content");
        super(null);
        this.b = list0;
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void add(int v, m m0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(m m0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof m ? this.contains(((m)object0)) : false;
    }

    public boolean contains(m m0) {
        A.checkNotNullParameter(m0, "element");
        return this.b.contains(m0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        return A.areEqual(this.b, object0);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public m get(int v) {
        return (m)this.b.get(v);
    }

    public int getSize() {
        return this.b.size();
    }

    @Override
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof m ? this.indexOf(((m)object0)) : -1;
    }

    public int indexOf(m m0) {
        A.checkNotNullParameter(m0, "element");
        return this.b.indexOf(m0);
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
    public final int lastIndexOf(Object object0) {
        return object0 instanceof m ? this.lastIndexOf(((m)object0)) : -1;
    }

    public int lastIndexOf(m m0) {
        A.checkNotNullParameter(m0, "element");
        return this.b.lastIndexOf(m0);
    }

    @Override
    public ListIterator listIterator() {
        return this.b.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return this.b.listIterator(v);
    }

    @Override
    public Object remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void replaceAll(UnaryOperator unaryOperator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object set(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public m set(int v, m m0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public void sort(Comparator comparator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public List subList(int v, int v1) {
        return this.b.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return r.toArray(this, arr_object);
    }

    @Override
    public String toString() {
        return s0.joinToString$default(this.b, ",", "[", "]", 0, null, null, 56, null);
    }
}

