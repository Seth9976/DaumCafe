package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

final class RegularImmutableSortedSet extends ImmutableSortedSet {
    static final RegularImmutableSortedSet NATURAL_EMPTY_SET;
    final transient ImmutableList elements;

    static {
        RegularImmutableSortedSet.NATURAL_EMPTY_SET = new RegularImmutableSortedSet(ImmutableList.of(), H5.natural());
    }

    public RegularImmutableSortedSet(ImmutableList immutableList0, Comparator comparator0) {
        super(comparator0);
        this.elements = immutableList0;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public ImmutableList asList() {
        return this.elements;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object ceiling(Object object0) {
        int v = this.tailIndex(object0, true);
        return v == this.size() ? null : this.elements.get(v);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        if(object0 != null) {
            try {
                if(this.unsafeBinarySearch(object0) >= 0) {
                    return true;
                }
            }
            catch(ClassCastException unused_ex) {
            }
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection collection0) {
        if(collection0 instanceof j5) {
            collection0 = ((j5)collection0).elementSet();
        }
        if(o6.hasSameComparator(this.comparator(), collection0) && collection0.size() > 1) {
            x7 x70 = this.iterator();
            Iterator iterator0 = collection0.iterator();
            if(!x70.hasNext()) {
                return false;
            }
            Object object0 = iterator0.next();
            Object object1 = x70.next();
            try {
                while(true) {
                    int v = this.unsafeCompare(object1, object0);
                    if(v < 0) {
                        if(!x70.hasNext()) {
                            return false;
                        }
                        object1 = x70.next();
                    }
                    else {
                        if(v != 0) {
                            break;
                        }
                        if(!iterator0.hasNext()) {
                            return true;
                        }
                        object0 = iterator0.next();
                    }
                }
            }
            catch(NullPointerException | ClassCastException unused_ex) {
            }
            return false;
        }
        return super.containsAll(collection0);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] arr_object, int v) {
        return this.elements.copyIntoArray(arr_object, v);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet createDescendingSet() {
        Comparator comparator0 = Collections.reverseOrder(this.comparator);
        return this.isEmpty() ? ImmutableSortedSet.emptySet(comparator0) : new RegularImmutableSortedSet(this.elements.reverse(), comparator0);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 descendingIterator() {
        return this.elements.reverse().iterator();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator descendingIterator() {
        return this.descendingIterator();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Set)) {
            return false;
        }
        if(this.size() != ((Set)object0).size()) {
            return false;
        }
        if(this.isEmpty()) {
            return true;
        }
        if(o6.hasSameComparator(this.comparator, ((Set)object0))) {
            Iterator iterator0 = ((Set)object0).iterator();
            try {
                x7 x70 = this.iterator();
                do {
                    if(!x70.hasNext()) {
                        return true;
                    }
                    Object object1 = x70.next();
                    Object object2 = iterator0.next();
                }
                while(object2 != null && this.unsafeCompare(object1, object2) == 0);
            }
            catch(ClassCastException | NoSuchElementException unused_ex) {
            }
            return false;
        }
        return this.containsAll(((Set)object0));
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object first() {
        if(this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(0);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object floor(Object object0) {
        int v = this.headIndex(object0, true);
        return v - 1 == -1 ? null : this.elements.get(v - 1);
    }

    public RegularImmutableSortedSet getSubSet(int v, int v1) {
        if(v == 0 && v1 == this.size()) {
            return this;
        }
        return v >= v1 ? ImmutableSortedSet.emptySet(this.comparator) : new RegularImmutableSortedSet(this.elements.subList(v, v1), this.comparator);
    }

    public int headIndex(Object object0, boolean z) {
        Object object1 = j0.checkNotNull(object0);
        int v = Collections.binarySearch(this.elements, object1, this.comparator());
        if(v >= 0) {
            return z ? v + 1 : v;
        }
        return ~v;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet headSetImpl(Object object0, boolean z) {
        return this.getSubSet(0, this.headIndex(object0, z));
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object higher(Object object0) {
        int v = this.tailIndex(object0, false);
        return v == this.size() ? null : this.elements.get(v);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public int indexOf(Object object0) {
        if(object0 == null) {
            return -1;
        }
        try {
            int v = Collections.binarySearch(this.elements, object0, this.unsafeComparator());
            if(v >= 0) {
                return v;
            }
        }
        catch(ClassCastException unused_ex) {
        }
        return -1;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public Object[] internalArray() {
        return this.elements.internalArray();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayEnd() {
        return this.elements.internalArrayEnd();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public int internalArrayStart() {
        return this.elements.internalArrayStart();
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return this.elements.isPartialView();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public x7 iterator() {
        return this.elements.iterator();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Iterator iterator() {
        return this.iterator();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object last() {
        if(this.isEmpty()) {
            throw new NoSuchElementException();
        }
        return this.elements.get(this.size() - 1);
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public Object lower(Object object0) {
        int v = this.headIndex(object0, false);
        return v - 1 == -1 ? null : this.elements.get(v - 1);
    }

    @Override
    public int size() {
        return this.elements.size();
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet subSetImpl(Object object0, boolean z, Object object1, boolean z1) {
        return this.tailSetImpl(object0, z).headSetImpl(object1, z1);
    }

    public int tailIndex(Object object0, boolean z) {
        Object object1 = j0.checkNotNull(object0);
        int v = Collections.binarySearch(this.elements, object1, this.comparator());
        if(v >= 0) {
            return z ? v : v + 1;
        }
        return ~v;
    }

    @Override  // com.google.common.collect.ImmutableSortedSet
    public ImmutableSortedSet tailSetImpl(Object object0, boolean z) {
        return this.getSubSet(this.tailIndex(object0, z), this.size());
    }

    private int unsafeBinarySearch(Object object0) {
        return Collections.binarySearch(this.elements, object0, this.unsafeComparator());
    }

    public Comparator unsafeComparator() {
        return this.comparator;
    }
}

