package com.google.common.base;

import java.io.Serializable;

final class Equivalence.Equals extends P implements Serializable {
    static final Equivalence.Equals INSTANCE = null;
    private static final long serialVersionUID = 1L;

    static {
        Equivalence.Equals.INSTANCE = new Equivalence.Equals();
    }

    public Equivalence.Equals() {
        super();
    }

    @Override  // com.google.common.base.P
    public boolean doEquivalent(Object object0, Object object1) {
        return object0.equals(object1);
    }

    @Override  // com.google.common.base.P
    public int doHash(Object object0) {
        return object0.hashCode();
    }

    private Object readResolve() {
        return Equivalence.Equals.INSTANCE;
    }
}

