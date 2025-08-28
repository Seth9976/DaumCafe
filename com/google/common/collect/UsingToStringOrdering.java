package com.google.common.collect;

import java.io.Serializable;

final class UsingToStringOrdering extends H5 implements Serializable {
    static final UsingToStringOrdering INSTANCE;
    private static final long serialVersionUID;

    static {
        UsingToStringOrdering.INSTANCE = new UsingToStringOrdering();
    }

    private UsingToStringOrdering() {
        super();
    }

    @Override  // com.google.common.collect.H5
    public int compare(Object object0, Object object1) {
        return object0.toString().compareTo(object1.toString());
    }

    private Object readResolve() {
        return UsingToStringOrdering.INSTANCE;
    }

    @Override
    public String toString() {
        return "Ordering.usingToString()";
    }
}

