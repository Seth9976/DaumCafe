package net.daum.android.cafe.activity.cafe.search;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class a implements V7.a, List {
    public final List b;

    public a(List list0) {
        super();
        this.b = list0;
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void add(int v, e e0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(e e0) {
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

    public static final a box-impl(List list0) {
        return new a(list0);
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public static List constructor-impl(List list0) {
        A.checkNotNullParameter(list0, "list");
        return list0;
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof e ? this.contains(((e)object0)) : false;
    }

    public boolean contains(e e0) {
        A.checkNotNullParameter(e0, "element");
        return a.contains-impl(this.b, e0);
    }

    public static boolean contains-impl(List list0, e e0) {
        A.checkNotNullParameter(e0, "element");
        return list0.contains(e0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return a.containsAll-impl(this.b, collection0);
    }

    public static boolean containsAll-impl(List list0, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return list0.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        return a.equals-impl(this.b, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(List list0, Object object0) {
        return object0 instanceof a ? A.areEqual(list0, ((a)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(List list0, List list1) {
        return A.areEqual(list0, list1);
    }

    public static final List filterMultiSelectedBoardList-impl(List list0, List list1) {
        A.checkNotNullParameter(list1, "boardList");
        List list2 = new ArrayList();
        for(Object object0: list1) {
            if(a.contains-impl(list0, ((e)object0))) {
                list2.add(object0);
            }
        }
        return list2;
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public e get(int v) {
        return a.get-impl(this.b, v);
    }

    public static e get-impl(List list0, int v) {
        return (e)list0.get(v);
    }

    public int getSize() {
        return a.getSize-impl(this.b);
    }

    public static int getSize-impl(List list0) {
        return list0.size();
    }

    @Override
    public int hashCode() {
        return a.hashCode-impl(this.b);
    }

    public static int hashCode-impl(List list0) {
        return list0.hashCode();
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof e ? this.indexOf(((e)object0)) : -1;
    }

    public int indexOf(e e0) {
        A.checkNotNullParameter(e0, "element");
        return a.indexOf-impl(this.b, e0);
    }

    public static int indexOf-impl(List list0, e e0) {
        A.checkNotNullParameter(e0, "element");
        return list0.indexOf(e0);
    }

    @Override
    public boolean isEmpty() {
        return a.isEmpty-impl(this.b);
    }

    public static boolean isEmpty-impl(List list0) {
        return list0.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return a.iterator-impl(this.b);
    }

    public static Iterator iterator-impl(List list0) {
        return list0.iterator();
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof e ? this.lastIndexOf(((e)object0)) : -1;
    }

    public int lastIndexOf(e e0) {
        A.checkNotNullParameter(e0, "element");
        return a.lastIndexOf-impl(this.b, e0);
    }

    public static int lastIndexOf-impl(List list0, e e0) {
        A.checkNotNullParameter(e0, "element");
        return list0.lastIndexOf(e0);
    }

    @Override
    public ListIterator listIterator() {
        return a.listIterator-impl(this.b);
    }

    @Override
    public ListIterator listIterator(int v) {
        return a.listIterator-impl(this.b, v);
    }

    public static ListIterator listIterator-impl(List list0) {
        return list0.listIterator();
    }

    public static ListIterator listIterator-impl(List list0, int v) {
        return list0.listIterator(v);
    }

    public static final List onEachCheckedWith-gP2fl04(List list0, v v0) {
        A.checkNotNullParameter(v0, "uiState");
        a a0 = a.box-impl(list0);
        for(Object object0: a0) {
            e e0 = (e)object0;
            if(v0 instanceof r) {
                e0.setChecked(true);
            }
            else if(v0 instanceof u) {
                e0.setChecked(A.areEqual(e0.getFldId(), ((u)v0).getSelectedBoard().getFldid()));
            }
            else {
                if(!(v0 instanceof t)) {
                    throw new NoWhenBranchMatchedException();
                }
                if(false) {
                    break;
                }
            }
        }
        return a0.unbox-impl();
    }

    @Override
    public Object remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public e remove(int v) {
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

    public e set(int v, e e0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public int size() {
        return this.getSize();
    }

    @Override
    public void sort(Comparator comparator0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public List subList(int v, int v1) {
        return a.subList-impl(this.b, v, v1);
    }

    public static List subList-impl(List list0, int v, int v1) {
        return list0.subList(v, v1);
    }

    @Override
    public Object[] toArray() {
        return kotlin.jvm.internal.r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return kotlin.jvm.internal.r.toArray(this, arr_object);
    }

    @Override
    public String toString() {
        return a.toString-impl(this.b);
    }

    public static String toString-impl(List list0) {
        return "BoardListForMultiSelect(list=" + list0 + ")";
    }

    public final List unbox-impl() {
        return this.b;
    }
}

