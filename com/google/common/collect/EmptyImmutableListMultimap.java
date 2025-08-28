package com.google.common.collect;

class EmptyImmutableListMultimap extends ImmutableListMultimap {
    static final EmptyImmutableListMultimap INSTANCE;
    private static final long serialVersionUID;

    static {
        EmptyImmutableListMultimap.INSTANCE = new EmptyImmutableListMultimap();
    }

    private EmptyImmutableListMultimap() {
        super(ImmutableMap.of(), 0);
    }

    private Object readResolve() {
        return EmptyImmutableListMultimap.INSTANCE;
    }
}

