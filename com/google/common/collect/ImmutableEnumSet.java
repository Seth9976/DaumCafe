package com.google.common.collect;

import java.io.Serializable;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;

final class ImmutableEnumSet extends ImmutableSet {
    static class EnumSerializedForm implements Serializable {
        final EnumSet delegate;
        private static final long serialVersionUID;

        public EnumSerializedForm(EnumSet enumSet0) {
            super();
            this.delegate = enumSet0;
        }

        public Object readResolve() {
            return new ImmutableEnumSet(this.delegate.clone(), null);
        }
    }

    private final transient EnumSet delegate;
    private transient int hashCode;

    private ImmutableEnumSet(EnumSet enumSet0) {
        super();
        this.delegate = enumSet0;
    }

    public ImmutableEnumSet(EnumSet enumSet0, Q1 q10) {
        this(enumSet0);
    }

    public static ImmutableSet asImmutable(EnumSet enumSet0) {
        switch(enumSet0.size()) {
            case 0: {
                return ImmutableSet.of();
            }
            case 1: {
                return ImmutableSet.of(D2.getOnlyElement(enumSet0));
            }
            default: {
                return new ImmutableEnumSet(enumSet0);
            }
        }
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean contains(Object object0) {
        return this.delegate.contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        if(collection0 instanceof ImmutableEnumSet) {
            collection0 = ((ImmutableEnumSet)collection0).delegate;
        }
        return this.delegate.containsAll(collection0);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof ImmutableEnumSet) {
            object0 = ((ImmutableEnumSet)object0).delegate;
        }
        return this.delegate.equals(object0);
    }

    @Override  // com.google.common.collect.ImmutableSet
    public int hashCode() {
        int v = this.hashCode;
        if(v == 0) {
            v = this.delegate.hashCode();
            this.hashCode = v;
        }
        return v;
    }

    @Override
    public boolean isEmpty() {
        return this.delegate.isEmpty();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public boolean isHashCodeFast() {
        return true;
    }

    @Override  // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override  // com.google.common.collect.ImmutableSet
    public x7 iterator() {
        return S2.unmodifiableIterator(this.delegate.iterator());
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Iterator iterator() {
        return this.iterator();
    }

    @Override
    public int size() {
        return this.delegate.size();
    }

    @Override
    public String toString() {
        return this.delegate.toString();
    }

    @Override  // com.google.common.collect.ImmutableSet
    public Object writeReplace() {
        return new EnumSerializedForm(this.delegate);
    }
}

