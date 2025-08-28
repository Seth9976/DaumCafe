package net.daum.android.cafe.v5.presentation.screen.otable.search;

import Tc.q;
import V7.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;

public class i0 implements q, d, List {
    public static final int $stable = 8;
    public final List b;
    public boolean c;
    public int d;

    public i0() {
        this(null, false, 0, 7, null);
    }

    public i0(List list0, boolean z, int v) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.b = list0;
        this.c = z;
        this.d = v;
    }

    public i0(List list0, boolean z, int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            list0 = new ArrayList();
        }
        if((v1 & 2) != 0) {
            z = false;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(list0, z, v);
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
        return this.b.get(v);
    }

    @Override  // Tc.q
    public boolean getCanPaginate() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.c;
    }

    @Override  // Tc.q
    public List getItems() {
        return this.b;
    }

    public int getSize() {
        return this.b.size();
    }

    public final int getTotalCount() {
        return this.d;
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
        return this.b.iterator();
    }

    @Override
    public int lastIndexOf(Object object0) {
        return this.b.lastIndexOf(object0);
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
        return this.b.remove(v);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.b.retainAll(collection0);
    }

    @Override
    public Object set(int v, Object object0) {
        return this.b.set(v, object0);
    }

    public final void setHasMore(boolean z) {
        this.c = z;
    }

    public final void setTotalCount(int v) {
        this.d = v;
    }

    @Override
    public final int size() {
        return this.getSize();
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
}

