package androidx.compose.ui.text.font;

import V7.a;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;

public final class z extends n implements a, List {
    public static final int $stable;
    public final List h;

    public z(List list0) {
        super(null);
        this.h = list0;
        if(list0.isEmpty()) {
            throw new IllegalStateException("At least one font should be passed to FontFamily");
        }
    }

    public void add(int v, q q0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(q q0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean add(Object object0) {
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

    public boolean contains(q q0) {
        return this.h.contains(q0);
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof q ? this.contains(((q)object0)) : false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return this.h.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof z ? A.areEqual(this.h, ((z)object0).h) : false;
    }

    public q get(int v) {
        return (q)this.h.get(v);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public final List getFonts() {
        return this.h;
    }

    public int getSize() {
        return this.h.size();
    }

    @Override
    public int hashCode() {
        return this.h.hashCode();
    }

    public int indexOf(q q0) {
        return this.h.indexOf(q0);
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof q ? this.indexOf(((q)object0)) : -1;
    }

    @Override
    public boolean isEmpty() {
        return this.h.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.h.iterator();
    }

    public int lastIndexOf(q q0) {
        return this.h.lastIndexOf(q0);
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof q ? this.lastIndexOf(((q)object0)) : -1;
    }

    @Override
    public ListIterator listIterator() {
        return this.h.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return this.h.listIterator(v);
    }

    public q remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object remove(int v) {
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

    public q set(int v, q q0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public Object set(int v, Object object0) {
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
        return this.h.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return r.toArray(this, arr_object);
    }

    @Override
    public String toString() {
        return androidx.compose.ui.contentcapture.a.u(new StringBuilder("FontListFontFamily(fonts="), this.h, ')');
    }
}

