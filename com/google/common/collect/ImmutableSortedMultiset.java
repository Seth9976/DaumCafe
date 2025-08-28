package com.google.common.collect;

import com.google.common.base.j0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

public abstract class ImmutableSortedMultiset extends ImmutableSortedMultisetFauxverideShim implements s6 {
    static final class SerializedForm implements Serializable {
        final Comparator comparator;
        final int[] counts;
        final Object[] elements;

        public SerializedForm(s6 s60) {
            super();
            this.comparator = s60.comparator();
            int v = s60.entrySet().size();
            this.elements = new Object[v];
            this.counts = new int[v];
            int v1 = 0;
            for(Object object0: s60.entrySet()) {
                this.elements[v1] = ((i5)object0).getElement();
                this.counts[v1] = ((i5)object0).getCount();
                ++v1;
            }
        }

        public Object readResolve() {
            o2 o20 = new o2(this.comparator);
            for(int v = 0; v < this.elements.length; ++v) {
                o20.addCopies(this.elements[v], this.counts[v]);
            }
            return o20.build();
        }
    }

    transient ImmutableSortedMultiset descendingMultiset;

    public ImmutableSortedMultiset() {
        super();
    }

    @Override  // com.google.common.collect.s6
    public final Comparator comparator() {
        return this.elementSet().comparator();
    }

    public static ImmutableSortedMultiset copyOf(Iterable iterable0) {
        return ImmutableSortedMultiset.copyOf(H5.natural(), iterable0);
    }

    public static ImmutableSortedMultiset copyOf(Comparator comparator0, Iterable iterable0) {
        if(iterable0 instanceof ImmutableSortedMultiset && comparator0.equals(((ImmutableSortedMultiset)iterable0).comparator())) {
            return ((ImmutableSortedMultiset)iterable0).isPartialView() ? ImmutableSortedMultiset.copyOfSortedEntries(comparator0, ((ImmutableSortedMultiset)iterable0).entrySet().asList()) : ((ImmutableSortedMultiset)iterable0);
        }
        return new o2(comparator0).addAll(iterable0).build();
    }

    public static ImmutableSortedMultiset copyOf(Comparator comparator0, Iterator iterator0) {
        j0.checkNotNull(comparator0);
        return new o2(comparator0).addAll(iterator0).build();
    }

    public static ImmutableSortedMultiset copyOf(Iterator iterator0) {
        return ImmutableSortedMultiset.copyOf(H5.natural(), iterator0);
    }

    public static ImmutableSortedMultiset copyOf(Comparable[] arr_comparable) {
        return ImmutableSortedMultiset.copyOf(H5.natural(), Arrays.asList(arr_comparable));
    }

    public static ImmutableSortedMultiset copyOfSorted(s6 s60) {
        return ImmutableSortedMultiset.copyOfSortedEntries(s60.comparator(), p3.newArrayList(s60.entrySet()));
    }

    private static ImmutableSortedMultiset copyOfSortedEntries(Comparator comparator0, Collection collection0) {
        if(collection0.isEmpty()) {
            return ImmutableSortedMultiset.emptyMultiset(comparator0);
        }
        R1 r10 = new R1(collection0.size());  // 初始化器: Lcom/google/common/collect/N1;-><init>(I)V
        long[] arr_v = new long[collection0.size() + 1];
        int v = 0;
        for(Object object0: collection0) {
            r10.add(((i5)object0).getElement());
            arr_v[v + 1] = arr_v[v] + ((long)((i5)object0).getCount());
            ++v;
        }
        return new RegularImmutableSortedMultiset(new RegularImmutableSortedSet(r10.build(), comparator0), arr_v, 0, collection0.size());
    }

    @Override  // com.google.common.collect.ImmutableSortedMultisetFauxverideShim, com.google.common.collect.s6
    public abstract int count(Object arg1);

    public ImmutableSortedMultiset descendingMultiset() {
        ImmutableSortedMultiset immutableSortedMultiset0 = this.descendingMultiset;
        if(immutableSortedMultiset0 == null) {
            immutableSortedMultiset0 = this.isEmpty() ? ImmutableSortedMultiset.emptyMultiset(H5.from(this.comparator()).reverse()) : new DescendingImmutableSortedMultiset(this);
            this.descendingMultiset = immutableSortedMultiset0;
        }
        return immutableSortedMultiset0;
    }

    @Override  // com.google.common.collect.s6
    public s6 descendingMultiset() {
        return this.descendingMultiset();
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public ImmutableSet elementSet() {
        return this.elementSet();
    }

    public abstract ImmutableSortedSet elementSet();

    @Override  // com.google.common.collect.s6
    public NavigableSet elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.s6, com.google.common.collect.ImmutableMultiset
    public Set elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.s6
    public SortedSet elementSet() {
        return this.elementSet();
    }

    public static ImmutableSortedMultiset emptyMultiset(Comparator comparator0) {
        return H5.natural().equals(comparator0) ? RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET : new RegularImmutableSortedMultiset(comparator0);
    }

    @Override  // com.google.common.collect.s6
    public abstract i5 firstEntry();

    public abstract ImmutableSortedMultiset headMultiset(Object arg1, BoundType arg2);

    @Override  // com.google.common.collect.s6
    public s6 headMultiset(Object object0, BoundType boundType0) {
        return this.headMultiset(object0, boundType0);
    }

    @Override  // com.google.common.collect.s6
    public abstract i5 lastEntry();

    public static o2 naturalOrder() {
        return new o2(H5.natural());
    }

    public static ImmutableSortedMultiset of() {
        return RegularImmutableSortedMultiset.NATURAL_EMPTY_MULTISET;
    }

    public static ImmutableSortedMultiset of(Comparable comparable0) {
        return new RegularImmutableSortedMultiset(((RegularImmutableSortedSet)ImmutableSortedSet.of(comparable0)), new long[]{0L, 1L}, 0, 1);
    }

    public static ImmutableSortedMultiset of(Comparable comparable0, Comparable comparable1) {
        return ImmutableSortedMultiset.copyOf(H5.natural(), Arrays.asList(new Comparable[]{comparable0, comparable1}));
    }

    public static ImmutableSortedMultiset of(Comparable comparable0, Comparable comparable1, Comparable comparable2) {
        return ImmutableSortedMultiset.copyOf(H5.natural(), Arrays.asList(new Comparable[]{comparable0, comparable1, comparable2}));
    }

    public static ImmutableSortedMultiset of(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable comparable3) {
        return ImmutableSortedMultiset.copyOf(H5.natural(), Arrays.asList(new Comparable[]{comparable0, comparable1, comparable2, comparable3}));
    }

    public static ImmutableSortedMultiset of(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        return ImmutableSortedMultiset.copyOf(H5.natural(), Arrays.asList(new Comparable[]{comparable0, comparable1, comparable2, comparable3, comparable4}));
    }

    public static ImmutableSortedMultiset of(Comparable comparable0, Comparable comparable1, Comparable comparable2, Comparable comparable3, Comparable comparable4, Comparable comparable5, Comparable[] arr_comparable) {
        ArrayList arrayList0 = p3.newArrayListWithCapacity(arr_comparable.length + 6);
        Collections.addAll(arrayList0, new Comparable[]{comparable0, comparable1, comparable2, comparable3, comparable4, comparable5});
        Collections.addAll(arrayList0, arr_comparable);
        return ImmutableSortedMultiset.copyOf(H5.natural(), arrayList0);
    }

    public static o2 orderedBy(Comparator comparator0) {
        return new o2(comparator0);
    }

    @Override  // com.google.common.collect.s6
    @Deprecated
    public final i5 pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.s6
    @Deprecated
    public final i5 pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    public static o2 reverseOrder() {
        return new o2(H5.natural().reverse());
    }

    public ImmutableSortedMultiset subMultiset(Object object0, BoundType boundType0, Object object1, BoundType boundType1) {
        j0.checkArgument(this.comparator().compare(object0, object1) <= 0, "Expected lowerBound <= upperBound but %s > %s", object0, object1);
        return this.tailMultiset(object0, boundType0).headMultiset(object1, boundType1);
    }

    @Override  // com.google.common.collect.s6
    public s6 subMultiset(Object object0, BoundType boundType0, Object object1, BoundType boundType1) {
        return this.subMultiset(object0, boundType0, object1, boundType1);
    }

    public abstract ImmutableSortedMultiset tailMultiset(Object arg1, BoundType arg2);

    @Override  // com.google.common.collect.s6
    public s6 tailMultiset(Object object0, BoundType boundType0) {
        return this.tailMultiset(object0, boundType0);
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public Object writeReplace() {
        return new SerializedForm(this);
    }
}

