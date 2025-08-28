package androidx.collection;

import V7.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;

public final class a0 implements d, List {
    public final c0 b;

    public a0(c0 c00) {
        A.checkNotNullParameter(c00, "objectList");
        super();
        this.b = c00;
    }

    @Override
    public void add(int v, Object object0) {
        this.b.add(v, object0);
    }

    @Override
    public boolean add(Object object0) {
        return this.b.add(object0);
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.addAll(v, collection0);
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.addAll(collection0);
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.containsAll(collection0);
    }

    @Override
    public Object get(int v) {
        s0.access$checkIndex(this, v);
        return this.b.get(v);
    }

    public int getSize() {
        return this.b.getSize();
    }

    @Override
    public int indexOf(Object object0) {
        return this.b.indexOf(object0);
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return new Z(this, 0);
    }

    @Override
    public int lastIndexOf(Object object0) {
        return this.b.lastIndexOf(object0);
    }

    @Override
    public ListIterator listIterator() {
        return new Z(this, 0);
    }

    @Override
    public ListIterator listIterator(int v) {
        return new Z(this, v);
    }

    @Override
    public final Object remove(int v) {
        return this.removeAt(v);
    }

    @Override
    public boolean remove(Object object0) {
        return this.b.remove(object0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.removeAll(collection0);
    }

    public Object removeAt(int v) {
        s0.access$checkIndex(this, v);
        return this.b.removeAt(v);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.retainAll(collection0);
    }

    @Override
    public Object set(int v, Object object0) {
        s0.access$checkIndex(this, v);
        return this.b.set(v, object0);
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public List subList(int v, int v1) {
        s0.access$checkSubIndex(this, v, v1);
        return new b0(this, v, v1);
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
}

