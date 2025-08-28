package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

public abstract class u6 extends s5 implements SortedSet {
    public final s6 b;

    public u6(s6 s60) {
        super();
        this.b = s60;
    }

    @Override  // com.google.common.collect.s5
    public final j5 a() {
        return this.b;
    }

    @Override
    public Comparator comparator() {
        return this.b.comparator();
    }

    @Override
    public Object first() {
        i5 i50 = this.b.firstEntry();
        if(i50 == null) {
            throw new NoSuchElementException();
        }
        return i50.getElement();
    }

    @Override
    public SortedSet headSet(Object object0) {
        return this.b.headMultiset(object0, BoundType.OPEN).elementSet();
    }

    @Override  // com.google.common.collect.s5
    public Iterator iterator() {
        return new S(this.b.entrySet().iterator(), 3);
    }

    @Override
    public Object last() {
        i5 i50 = this.b.lastEntry();
        if(i50 == null) {
            throw new NoSuchElementException();
        }
        return i50.getElement();
    }

    @Override
    public SortedSet subSet(Object object0, Object object1) {
        return this.b.subMultiset(object0, BoundType.CLOSED, object1, BoundType.OPEN).elementSet();
    }

    @Override
    public SortedSet tailSet(Object object0) {
        return this.b.tailMultiset(object0, BoundType.CLOSED).elementSet();
    }
}

