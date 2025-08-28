package io.reactivex.internal.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicInteger;

public final class VolatileSizeArrayList extends AtomicInteger implements List, RandomAccess {
    final ArrayList list;
    private static final long serialVersionUID = 0x3720CA74D4749213L;

    public VolatileSizeArrayList() {
        super();
        this.list = new ArrayList();
    }

    public VolatileSizeArrayList(int v) {
        super();
        this.list = new ArrayList(v);
    }

    @Override
    public void add(int v, Object object0) {
        this.list.add(v, object0);
        this.lazySet(this.list.size());
    }

    @Override
    public boolean add(Object object0) {
        boolean z = this.list.add(object0);
        this.lazySet(this.list.size());
        return z;
    }

    @Override
    public boolean addAll(int v, Collection collection0) {
        boolean z = this.list.addAll(v, collection0);
        this.lazySet(this.list.size());
        return z;
    }

    @Override
    public boolean addAll(Collection collection0) {
        boolean z = this.list.addAll(collection0);
        this.lazySet(this.list.size());
        return z;
    }

    @Override
    public void clear() {
        this.list.clear();
        this.lazySet(0);
    }

    @Override
    public boolean contains(Object object0) {
        return this.list.contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        return this.list.containsAll(collection0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof VolatileSizeArrayList ? this.list.equals(((VolatileSizeArrayList)object0).list) : this.list.equals(object0);
    }

    @Override
    public Object get(int v) {
        return this.list.get(v);
    }

    @Override
    public int hashCode() {
        return this.list.hashCode();
    }

    @Override
    public int indexOf(Object object0) {
        return this.list.indexOf(object0);
    }

    @Override
    public boolean isEmpty() {
        return this.get() == 0;
    }

    @Override
    public Iterator iterator() {
        return this.list.iterator();
    }

    @Override
    public int lastIndexOf(Object object0) {
        return this.list.lastIndexOf(object0);
    }

    @Override
    public ListIterator listIterator() {
        return this.list.listIterator();
    }

    @Override
    public ListIterator listIterator(int v) {
        return this.list.listIterator(v);
    }

    @Override
    public Object remove(int v) {
        Object object0 = this.list.remove(v);
        this.lazySet(this.list.size());
        return object0;
    }

    @Override
    public boolean remove(Object object0) {
        boolean z = this.list.remove(object0);
        this.lazySet(this.list.size());
        return z;
    }

    @Override
    public boolean removeAll(Collection collection0) {
        boolean z = this.list.removeAll(collection0);
        this.lazySet(this.list.size());
        return z;
    }

    @Override
    public boolean retainAll(Collection collection0) {
        boolean z = this.list.retainAll(collection0);
        this.lazySet(this.list.size());
        return z;
    }

    @Override
    public Object set(int v, Object object0) {
        return this.list.set(v, object0);
    }

    @Override
    public int size() {
        return this.get();
    }

    @Override
    public List subList(int v, int v1) {
        return this.list.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return this.list.toArray();
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        return this.list.toArray(arr_object);
    }

    @Override
    public String toString() {
        return this.list.toString();
    }
}

