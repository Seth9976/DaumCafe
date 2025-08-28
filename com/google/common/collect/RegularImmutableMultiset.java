package com.google.common.collect;

import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.io.Serializable;
import java.util.Set;

class RegularImmutableMultiset extends ImmutableMultiset {
    final class ElementSet extends IndexedImmutableSet {
        private ElementSet(RegularImmutableMultiset regularImmutableMultiset0) {
            RegularImmutableMultiset.this = regularImmutableMultiset0;
            super();
        }

        public ElementSet(RegularImmutableMultiset regularImmutableMultiset0, Q5 q50) {
            this(regularImmutableMultiset0);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean contains(Object object0) {
            return RegularImmutableMultiset.this.contains(object0);
        }

        @Override  // com.google.common.collect.IndexedImmutableSet
        public Object get(int v) {
            return RegularImmutableMultiset.this.contents.c(v);
        }

        @Override  // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override
        public int size() {
            return RegularImmutableMultiset.this.contents.c;
        }
    }

    static class SerializedForm implements Serializable {
        final int[] counts;
        final Object[] elements;
        private static final long serialVersionUID;

        public SerializedForm(j5 j50) {
            super();
            int v = j50.entrySet().size();
            this.elements = new Object[v];
            this.counts = new int[v];
            int v1 = 0;
            for(Object object0: j50.entrySet()) {
                this.elements[v1] = ((i5)object0).getElement();
                this.counts[v1] = ((i5)object0).getCount();
                ++v1;
            }
        }

        public Object readResolve() {
            e2 e20 = new e2(this.elements.length);
            for(int v = 0; true; ++v) {
                Object[] arr_object = this.elements;
                if(v >= arr_object.length) {
                    break;
                }
                e20.addCopies(arr_object[v], this.counts[v]);
            }
            return e20.build();
        }
    }

    static final RegularImmutableMultiset EMPTY;
    final transient D5 contents;
    private transient ImmutableSet elementSet;
    private final transient int size;

    static {
        RegularImmutableMultiset.EMPTY = new RegularImmutableMultiset(new D5());
    }

    public RegularImmutableMultiset(D5 d50) {
        super();
        this.contents = d50;
        long v = 0L;
        for(int v1 = 0; v1 < d50.c; ++v1) {
            v += (long)d50.d(v1);
        }
        this.size = l.saturatedCast(v);
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public int count(Object object0) {
        return this.contents.get(object0);
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public ImmutableSet elementSet() {
        ImmutableSet immutableSet0 = this.elementSet;
        if(immutableSet0 == null) {
            immutableSet0 = new ElementSet(this, null);
            this.elementSet = immutableSet0;
        }
        return immutableSet0;
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public Set elementSet() {
        return this.elementSet();
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public i5 getEntry(int v) {
        j0.checkElementIndex(v, this.contents.c);
        return new C5(this.contents, v);
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override  // com.google.common.collect.j5
    public int size() {
        return this.size;
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public Object writeReplace() {
        return new SerializedForm(this);
    }
}

