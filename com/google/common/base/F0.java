package com.google.common.base;

import java.util.Iterator;

public final class f0 implements Iterable {
    public final Iterable b;

    public f0(Iterable iterable0) {
        super();
        this.b = iterable0;
    }

    @Override
    public Iterator iterator() {
        return new e0(this);
    }
}

