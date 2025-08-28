package com.google.common.collect;

class EmptyImmutableSetMultimap extends ImmutableSetMultimap {
    static final EmptyImmutableSetMultimap INSTANCE;
    private static final long serialVersionUID;

    static {
        EmptyImmutableSetMultimap.INSTANCE = new EmptyImmutableSetMultimap();
    }

    private EmptyImmutableSetMultimap() {
        super(ImmutableMap.of(), 0, null);
    }

    private Object readResolve() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }
}

