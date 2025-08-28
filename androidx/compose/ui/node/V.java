package androidx.compose.ui.node;

import V7.a;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;

public final class v implements a, List {
    public final int b;
    public final int c;
    public final w d;

    public v(w w0, int v, int v1) {
        this.d = w0;
        super();
        this.b = v;
        this.c = v1;
    }

    public void add(int v, androidx.compose.ui.v v1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(androidx.compose.ui.v v0) {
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

    public boolean contains(androidx.compose.ui.v v0) {
        return this.indexOf(v0) != -1;
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof androidx.compose.ui.v ? this.contains(((androidx.compose.ui.v)object0)) : false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        for(Object object0: collection0) {
            if(!this.contains(((androidx.compose.ui.v)object0))) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public androidx.compose.ui.v get(int v) {
        Object object0 = w.access$getValues$p(this.d)[v + this.b];
        A.checkNotNull(object0, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (androidx.compose.ui.v)object0;
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public final int getMaxIndex() {
        return this.c;
    }

    public final int getMinIndex() {
        return this.b;
    }

    public int getSize() {
        return this.c - this.b;
    }

    public int indexOf(androidx.compose.ui.v v0) {
        int v1 = this.b;
        int v2 = this.c;
        if(v1 <= v2) {
            for(int v3 = v1; true; ++v3) {
                if(A.areEqual(w.access$getValues$p(this.d)[v3], v0)) {
                    return v3 - v1;
                }
                if(v3 == v2) {
                    break;
                }
            }
        }
        return -1;
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof androidx.compose.ui.v ? this.indexOf(((androidx.compose.ui.v)object0)) : -1;
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override
    public Iterator iterator() {
        return new u(this.d, this.b, this.b, this.c);
    }

    public int lastIndexOf(androidx.compose.ui.v v0) {
        int v1 = this.c;
        int v2 = this.b;
        if(v2 <= v1) {
            while(true) {
                if(A.areEqual(w.access$getValues$p(this.d)[v1], v0)) {
                    return v1 - v2;
                }
                if(v1 == v2) {
                    break;
                }
                --v1;
            }
        }
        return -1;
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof androidx.compose.ui.v ? this.lastIndexOf(((androidx.compose.ui.v)object0)) : -1;
    }

    @Override
    public ListIterator listIterator() {
        return new u(this.d, this.b, this.b, this.c);
    }

    @Override
    public ListIterator listIterator(int v) {
        return new u(this.d, v + this.b, this.b, this.c);
    }

    public androidx.compose.ui.v remove(int v) {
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

    public androidx.compose.ui.v set(int v, androidx.compose.ui.v v1) {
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
        return new v(this.d, v + this.b, this.b + v1);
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

