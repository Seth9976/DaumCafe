package com.google.common.collect;

abstract class ImmutableSortedMultisetFauxverideShim extends ImmutableMultiset {
    public ImmutableSortedMultisetFauxverideShim() {
        super();
    }

    @Deprecated
    public static o2 builder() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static ImmutableSortedMultiset copyOf(Object[] arr_object) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.common.collect.ImmutableMultiset
    public abstract int count(Object arg1);

    @Deprecated
    public static ImmutableSortedMultiset of(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static ImmutableSortedMultiset of(Object object0, Object object1) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static ImmutableSortedMultiset of(Object object0, Object object1, Object object2) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static ImmutableSortedMultiset of(Object object0, Object object1, Object object2, Object object3) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static ImmutableSortedMultiset of(Object object0, Object object1, Object object2, Object object3, Object object4) {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static ImmutableSortedMultiset of(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object[] arr_object) {
        throw new UnsupportedOperationException();
    }
}

