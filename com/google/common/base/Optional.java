package com.google.common.base;

import java.io.Serializable;
import java.util.Set;

public abstract class Optional implements Serializable {
    private static final long serialVersionUID;

    public Optional() {
        super();
    }

    public static Optional absent() {
        return Absent.withType();
    }

    public abstract Set asSet();

    @Override
    public abstract boolean equals(Object arg1);

    public static Optional fromNullable(Object object0) {
        return object0 == null ? Optional.absent() : new Present(object0);
    }

    public abstract Object get();

    @Override
    public abstract int hashCode();

    public abstract boolean isPresent();

    public static Optional of(Object object0) {
        return new Present(j0.checkNotNull(object0));
    }

    public abstract Optional or(Optional arg1);

    public abstract Object or(E0 arg1);

    public abstract Object or(Object arg1);

    public abstract Object orNull();

    public static Iterable presentInstances(Iterable iterable0) {
        j0.checkNotNull(iterable0);
        return new f0(iterable0);
    }

    @Override
    public abstract String toString();

    public abstract Optional transform(Q arg1);
}

