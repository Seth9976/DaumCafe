package androidx.compose.runtime.collection;

import V7.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.r;

public final class b implements d, List {
    public final e b;

    public b(e e0) {
        super();
        this.b = e0;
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
        return this.b.addAll(v, collection0);
    }

    @Override
    public boolean addAll(Collection collection0) {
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
        return this.b.containsAll(collection0);
    }

    @Override
    public Object get(int v) {
        f.access$checkIndex(this, v);
        return this.b.getContent()[v];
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
        return new androidx.compose.runtime.collection.d(this, 0);
    }

    @Override
    public int lastIndexOf(Object object0) {
        return this.b.lastIndexOf(object0);
    }

    @Override
    public ListIterator listIterator() {
        return new androidx.compose.runtime.collection.d(this, 0);
    }

    @Override
    public ListIterator listIterator(int v) {
        return new androidx.compose.runtime.collection.d(this, v);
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
        return this.b.removeAll(collection0);
    }

    public Object removeAt(int v) {
        f.access$checkIndex(this, v);
        return this.b.removeAt(v);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        return this.b.retainAll(collection0);
    }

    @Override
    public Object set(int v, Object object0) {
        f.access$checkIndex(this, v);
        return this.b.set(v, object0);
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public List subList(int v, int v1) {
        f.access$checkSubIndex(this, v, v1);
        return new c(this, v, v1);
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

