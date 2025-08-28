package com.google.common.base;

import java.util.Collections;
import java.util.Set;

final class Absent extends Optional {
    static final Absent INSTANCE;
    private static final long serialVersionUID;

    static {
        Absent.INSTANCE = new Absent();
    }

    private Absent() {
        super();
    }

    @Override  // com.google.common.base.Optional
    public Set asSet() {
        return Collections.emptySet();
    }

    @Override  // com.google.common.base.Optional
    public boolean equals(Object object0) {
        return object0 == this;
    }

    @Override  // com.google.common.base.Optional
    public Object get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override  // com.google.common.base.Optional
    public int hashCode() {
        return 2040732332;
    }

    @Override  // com.google.common.base.Optional
    public boolean isPresent() {
        return false;
    }

    @Override  // com.google.common.base.Optional
    public Optional or(Optional optional0) {
        return (Optional)j0.checkNotNull(optional0);
    }

    @Override  // com.google.common.base.Optional
    public Object or(E0 e00) {
        return j0.checkNotNull(e00.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    @Override  // com.google.common.base.Optional
    public Object or(Object object0) {
        return j0.checkNotNull(object0, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override  // com.google.common.base.Optional
    public Object orNull() {
        return null;
    }

    private Object readResolve() {
        return Absent.INSTANCE;
    }

    @Override  // com.google.common.base.Optional
    public String toString() {
        return "Optional.absent()";
    }

    @Override  // com.google.common.base.Optional
    public Optional transform(Q q0) {
        j0.checkNotNull(q0);
        return Optional.absent();
    }

    public static Optional withType() {
        return Absent.INSTANCE;
    }
}

