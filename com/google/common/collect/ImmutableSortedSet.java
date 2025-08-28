package com.google.common.collect;

import com.google.common.base.j0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

public abstract class ImmutableSortedSet extends ImmutableSortedSetFauxverideShim implements n6, NavigableSet {
    static class SerializedForm implements Serializable {
        final Comparator comparator;
        final Object[] elements;
        private static final long serialVersionUID;

        public SerializedForm(Comparator comparator0, Object[] arr_object) {
            super();
            this.comparator = comparator0;
            this.elements = arr_object;
        }

        public Object readResolve() {
            return new p2(this.comparator).add(this.elements).build();
        }
    }

    final transient Comparator comparator;
    transient ImmutableSortedSet descendingSet;

    public ImmutableSortedSet(Comparator comparator0) {
        super();
        this.comparator = comparator0;
    }

    @Override
    public Object ceiling(Object object0) {
        return D2.getFirst(this.tailSet(object0, true), null);
    }

    @Override  // com.google.common.collect.n6
    public Comparator comparator() {
        return this.comparator;
    }

    public static ImmutableSortedSet construct(Comparator comparator0, int v, Object[] arr_object) {
        if(v == 0) {
            return ImmutableSortedSet.emptySet(comparator0);
        }
        B5.a(arr_object, v);
        Arrays.sort(arr_object, 0, v, comparator0);
        int v2 = 1;
        for(int v1 = 1; v1 < v; ++v1) {
            Object object0 = arr_object[v1];
            if(comparator0.compare(object0, arr_object[v2 - 1]) != 0) {
                arr_object[v2] = object0;
                ++v2;
            }
        }
        Arrays.fill(arr_object, v2, v, null);
        if(v2 < arr_object.length / 2) {
            arr_object = Arrays.copyOf(arr_object, v2);
        }
        return new RegularImmutableSortedSet(ImmutableList.asImmutableList(arr_object, v2), comparator0);
    }

    public static ImmutableSortedSet copyOf(Iterable iterable0) {
        return ImmutableSortedSet.copyOf(H5.natural(), iterable0);
    }

    public static ImmutableSortedSet copyOf(Collection collection0) {
        return ImmutableSortedSet.copyOf(H5.natural(), collection0);
    }

    public static ImmutableSortedSet copyOf(Comparator comparator0, Iterable iterable0) {
        j0.checkNotNull(comparator0);
        if(o6.hasSameComparator(comparator0, iterable0) && iterable0 instanceof ImmutableSortedSet && !((ImmutableSortedSet)iterable0).isPartialView()) {
            return (ImmutableSortedSet)iterable0;
        }
        Collection collection0 = iterable0 instanceof Collection ? ((Collection)iterable0) : p3.newArrayList(iterable0.iterator());
        Object[] arr_object = collection0.toArray();
        return ImmutableSortedSet.construct(comparator0, arr_object.length, arr_object);
    }

    public static ImmutableSortedSet copyOf(Comparator comparator0, Collection collection0) {
        return ImmutableSortedSet.copyOf(comparator0, collection0);
    }

    public static ImmutableSortedSet copyOf(Comparator comparator0, Iterator iterator0) {
        return new p2(comparator0).addAll(iterator0).build();
    }

    public static ImmutableSortedSet copyOf(Iterator iterator0) {
        return ImmutableSortedSet.copyOf(H5.natural(), iterator0);
    }

    public static ImmutableSortedSet copyOf(Comparable[] arr_comparable) {
        Comparable[] arr_comparable1 = (Comparable[])arr_comparable.clone();
        return ImmutableSortedSet.construct(H5.natural(), arr_comparable.length, arr_comparable1);
    }

    public static ImmutableSortedSet copyOfSorted(SortedSet sortedSet0) {
        Comparator comparator0 = o6.comparator(sortedSet0);
        ImmutableList immutableList0 = ImmutableList.copyOf(sortedSet0);
        return immutableList0.isEmpty() ? ImmutableSortedSet.emptySet(comparator0) : new RegularImmutableSortedSet(immutableList0, comparator0);
    }

    public abstract ImmutableSortedSet createDescendingSet();

    public abstract x7 descendingIterator();

    @Override
    public Iterator descendingIterator() {
        return this.descendingIterator();
    }

    public ImmutableSortedSet descendingSet() {
        ImmutableSortedSet immutableSortedSet0 = this.descendingSet;
        if(immutableSortedSet0 == null) {
            immutableSortedSet0 = this.createDescendingSet();
            this.descendingSet = immutableSortedSet0;
            immutableSortedSet0.descendingSet = this;
        }
        return immutableSortedSet0;
    }

    @Override
    public NavigableSet descendingSet() {
        return this.descendingSet();
    }

    // 去混淆评级： 低(20)
    public static RegularImmutableSortedSet emptySet(Comparator comparator0) {
        return H5.natural().equals(comparator0) ? RegularImmutableSortedSet.NATURAL_EMPTY_SET : new RegularImmutableSortedSet(ImmutableList.of(), comparator0);
    }

    @Override
    public Object first() {
        return this.iterator().next();
    }

    @Override
    public Object floor(Object object0) {
        return S2.getNext(this.headSet(object0, true).descendingIterator(), null);
    }

    public ImmutableSortedSet headSet(Object object0) {
        return this.headSet(object0, false);
    }

    public ImmutableSortedSet headSet(Object object0, boolean z) {
        return this.headSetImpl(j0.checkNotNull(object0), z);
    }

    @Override
    public NavigableSet headSet(Object object0, boolean z) {
        return this.headSet(object0, z);
    }

    @Override
    public SortedSet headSet(Object object0) {
        return this.headSet(object0);
    }

    public abstract ImmutableSortedSet headSetImpl(Object arg1, boolean arg2);

    @Override
    public Object higher(Object object0) {
        return D2.getFirst(this.tailSet(object0, false), null);
    }

    public abstract int indexOf(Object arg1);

    @Override  // com.google.common.collect.ImmutableSet
    public abstract x7 iterator();

    @Override  // com.google.common.collect.n6, com.google.common.collect.ImmutableSet
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public Object last() {
        return this.descendingIterator().next();
    }

    @Override
    public Object lower(Object object0) {
        return S2.getNext(this.headSet(object0, false).descendingIterator(), null);
    }

    public static p2 naturalOrder() {
        return new p2(H5.natural());
    }

    public static ImmutableSortedSet of() {
        return RegularImmutableSortedSet.NATURAL_EMPTY_SET;
    }

    public static ImmutableSortedSet of(Comparable comparable0) {
        return new RegularImmutableSortedSet(ImmutableList.of(comparable0), H5.natural());
    }

    public static ImmutableSortedSet of(Comparable comparable0, Comparable comparable1) {
        return ImmutableSortedSet.construct(H5.natural(), 2, new Comparable[]{comparable0, comparable1});
    }

    public static ImmutableSortedSet of(Comparable comparable0, Comparable comparable1, Comparable comparable2) {
        return ImmutableSortedSet.construct(H5.natural(), 3, new Comparable[]{comparable0, comparable1, comparable2});
    }

    public static ImmutableSortedSet of(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable comparable3) {
        return ImmutableSortedSet.construct(H5.natural(), 4, new Comparable[]{comparable0, comparable1, comparable2, comparable3});
    }

    public static ImmutableSortedSet of(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        return ImmutableSortedSet.construct(H5.natural(), 5, new Comparable[]{comparable0, comparable1, comparable2, comparable3, comparable4});
    }

    public static ImmutableSortedSet of(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5, Comparable[] arr_comparable) {
        Comparable[] arr_comparable1 = new Comparable[arr_comparable.length + 6];
        arr_comparable1[0] = comparable0;
        arr_comparable1[1] = comparable1;
        arr_comparable1[2] = comparable2;
        arr_comparable1[3] = comparable3;
        arr_comparable1[4] = comparable4;
        arr_comparable1[5] = comparable5;
        System.arraycopy(arr_comparable, 0, arr_comparable1, 6, arr_comparable.length);
        return ImmutableSortedSet.construct(H5.natural(), arr_comparable.length + 6, arr_comparable1);
    }

    public static p2 orderedBy(Comparator comparator0) {
        return new p2(comparator0);
    }

    @Override
    @Deprecated
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override
    @Deprecated
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static p2 reverseOrder() {
        return new p2(Collections.reverseOrder());
    }

    public ImmutableSortedSet subSet(Object object0, Object object1) {
        return this.subSet(object0, true, object1, false);
    }

    public ImmutableSortedSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        j0.checkNotNull(object0);
        j0.checkNotNull(object1);
        j0.checkArgument(this.comparator.compare(object0, object1) <= 0);
        return this.subSetImpl(object0, z, object1, z1);
    }

    @Override
    public NavigableSet subSet(Object object0, boolean z, Object object1, boolean z1) {
        return this.subSet(object0, z, object1, z1);
    }

    @Override
    public SortedSet subSet(Object object0, Object object1) {
        return this.subSet(object0, object1);
    }

    public abstract ImmutableSortedSet subSetImpl(Object arg1, boolean arg2, Object arg3, boolean arg4);

    public ImmutableSortedSet tailSet(Object object0) {
        return this.tailSet(object0, true);
    }

    public ImmutableSortedSet tailSet(Object object0, boolean z) {
        return this.tailSetImpl(j0.checkNotNull(object0), z);
    }

    @Override
    public NavigableSet tailSet(Object object0, boolean z) {
        return this.tailSet(object0, z);
    }

    @Override
    public SortedSet tailSet(Object object0) {
        return this.tailSet(object0);
    }

    public abstract ImmutableSortedSet tailSetImpl(Object arg1, boolean arg2);

    public static int unsafeCompare(Comparator comparator0, Object object0, Object object1) {
        return comparator0.compare(object0, object1);
    }

    public int unsafeCompare(Object object0, Object object1) {
        return ImmutableSortedSet.unsafeCompare(this.comparator, object0, object1);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Object writeReplace() {
        Object[] arr_object = this.toArray();
        return new SerializedForm(this.comparator, arr_object);
    }
}

