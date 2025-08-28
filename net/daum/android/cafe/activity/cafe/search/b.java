package net.daum.android.cafe.activity.cafe.search;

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
import net.daum.android.cafe.model.Board;

public final class b implements a, List {
    public final List b;

    public b(List list0) {
        super();
        this.b = list0;
    }

    @Override
    public void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void add(int v, Board board0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(Board board0) {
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

    public static final b box-impl(List list0) {
        return new b(list0);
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
        return object0 instanceof Board ? this.contains(((Board)object0)) : false;
    }

    public boolean contains(Board board0) {
        A.checkNotNullParameter(board0, "element");
        return b.contains-impl(this.b, board0);
    }

    public static boolean contains-impl(List list0, Board board0) {
        A.checkNotNullParameter(board0, "element");
        return list0.contains(board0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return b.containsAll-impl(this.b, collection0);
    }

    public static boolean containsAll-impl(List list0, Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return list0.containsAll(collection0);
    }

    @Override
    public boolean equals(Object object0) {
        return b.equals-impl(this.b, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(List list0, Object object0) {
        return object0 instanceof b ? A.areEqual(list0, ((b)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(List list0, List list1) {
        return A.areEqual(list0, list1);
    }

    @Override
    public Object get(int v) {
        return this.get(v);
    }

    public Board get(int v) {
        return b.get-impl(this.b, v);
    }

    public static Board get-impl(List list0, int v) {
        return (Board)list0.get(v);
    }

    public static final Board getSingleSelectedBoard-impl(List list0, List list1) {
        A.checkNotNullParameter(list1, "boardList");
        if(list1.size() == 1) {
            for(Object object0: b.box-impl(list0)) {
                if(A.areEqual(((Board)object0).getFldid(), ((e)s0.first(list1)).getFldId())) {
                    return object0;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    public int getSize() {
        return b.getSize-impl(this.b);
    }

    public static int getSize-impl(List list0) {
        return list0.size();
    }

    @Override
    public int hashCode() {
        return b.hashCode-impl(this.b);
    }

    public static int hashCode-impl(List list0) {
        return list0.hashCode();
    }

    @Override
    public final int indexOf(Object object0) {
        return object0 instanceof Board ? this.indexOf(((Board)object0)) : -1;
    }

    public int indexOf(Board board0) {
        A.checkNotNullParameter(board0, "element");
        return b.indexOf-impl(this.b, board0);
    }

    public static int indexOf-impl(List list0, Board board0) {
        A.checkNotNullParameter(board0, "element");
        return list0.indexOf(board0);
    }

    @Override
    public boolean isEmpty() {
        return b.isEmpty-impl(this.b);
    }

    public static boolean isEmpty-impl(List list0) {
        return list0.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return b.iterator-impl(this.b);
    }

    public static Iterator iterator-impl(List list0) {
        return list0.iterator();
    }

    @Override
    public final int lastIndexOf(Object object0) {
        return object0 instanceof Board ? this.lastIndexOf(((Board)object0)) : -1;
    }

    public int lastIndexOf(Board board0) {
        A.checkNotNullParameter(board0, "element");
        return b.lastIndexOf-impl(this.b, board0);
    }

    public static int lastIndexOf-impl(List list0, Board board0) {
        A.checkNotNullParameter(board0, "element");
        return list0.lastIndexOf(board0);
    }

    @Override
    public ListIterator listIterator() {
        return b.listIterator-impl(this.b);
    }

    @Override
    public ListIterator listIterator(int v) {
        return b.listIterator-impl(this.b, v);
    }

    public static ListIterator listIterator-impl(List list0) {
        return list0.listIterator();
    }

    public static ListIterator listIterator-impl(List list0, int v) {
        return list0.listIterator(v);
    }

    @Override
    public Object remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public Board remove(int v) {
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

    public Board set(int v, Board board0) {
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
        return b.subList-impl(this.b, v, v1);
    }

    public static List subList-impl(List list0, int v, int v1) {
        return list0.subList(v, v1);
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
        return b.toString-impl(this.b);
    }

    public static String toString-impl(List list0) {
        return "BoardListForSingleSelect(list=" + list0 + ")";
    }

    public final List unbox-impl() {
        return this.b;
    }
}

