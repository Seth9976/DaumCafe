package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;

final class UnmodifiableSortedMultiset extends Multisets.UnmodifiableMultiset implements s6 {
    private transient UnmodifiableSortedMultiset descendingMultiset;
    private static final long serialVersionUID;

    public UnmodifiableSortedMultiset(s6 s60) {
        super(s60);
    }

    @Override  // com.google.common.collect.s6
    public Comparator comparator() {
        return this.delegate().comparator();
    }

    public NavigableSet createElementSet() {
        return m6.unmodifiableNavigableSet(this.delegate().elementSet());
    }

    @Override  // com.google.common.collect.Multisets$UnmodifiableMultiset
    public Set createElementSet() {
        return this.createElementSet();
    }

    @Override  // com.google.common.collect.Multisets$UnmodifiableMultiset
    public j5 delegate() {
        return this.delegate();
    }

    public s6 delegate() {
        return (s6)super.delegate();
    }

    @Override  // com.google.common.collect.Multisets$UnmodifiableMultiset
    public Object delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.Multisets$UnmodifiableMultiset
    public Collection delegate() {
        return this.delegate();
    }

    @Override  // com.google.common.collect.s6
    public s6 descendingMultiset() {
        UnmodifiableSortedMultiset unmodifiableSortedMultiset0 = this.descendingMultiset;
        if(unmodifiableSortedMultiset0 == null) {
            unmodifiableSortedMultiset0 = new UnmodifiableSortedMultiset(this.delegate().descendingMultiset());
            unmodifiableSortedMultiset0.descendingMultiset = this;
            this.descendingMultiset = unmodifiableSortedMultiset0;
        }
        return unmodifiableSortedMultiset0;
    }

    @Override  // com.google.common.collect.s6
    public NavigableSet elementSet() {
        return (NavigableSet)super.elementSet();
    }

    @Override  // com.google.common.collect.Multisets$UnmodifiableMultiset, com.google.common.collect.s6
    public Set elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.s6
    public SortedSet elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.s6
    public i5 firstEntry() {
        return this.delegate().firstEntry();
    }

    @Override  // com.google.common.collect.s6
    public s6 headMultiset(Object object0, BoundType boundType0) {
        return y5.unmodifiableSortedMultiset(this.delegate().headMultiset(object0, boundType0));
    }

    @Override  // com.google.common.collect.s6
    public i5 lastEntry() {
        return this.delegate().lastEntry();
    }

    @Override  // com.google.common.collect.s6
    public i5 pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.s6
    public i5 pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.s6
    public s6 subMultiset(Object object0, BoundType boundType0, Object object1, BoundType boundType1) {
        return y5.unmodifiableSortedMultiset(this.delegate().subMultiset(object0, boundType0, object1, boundType1));
    }

    @Override  // com.google.common.collect.s6
    public s6 tailMultiset(Object object0, BoundType boundType0) {
        return y5.unmodifiableSortedMultiset(this.delegate().tailMultiset(object0, boundType0));
    }
}

