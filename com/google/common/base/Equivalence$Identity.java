package com.google.common.base;

import java.io.Serializable;

final class Equivalence.Identity extends P implements Serializable {
    static final Equivalence.Identity INSTANCE = null;
    private static final long serialVersionUID = 1L;

    static {
        Equivalence.Identity.INSTANCE = new Equivalence.Identity();
    }

    public Equivalence.Identity() {
        super();
    }

    @Override  // com.google.common.base.P
    public boolean doEquivalent(Object object0, Object object1) {
        return false;
    }

    @Override  // com.google.common.base.P
    public int doHash(Object object0) {
        return System.identityHashCode(object0);
    }

    private Object readResolve() {
        return Equivalence.Identity.INSTANCE;
    }
}

