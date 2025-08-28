package com.google.common.base;

import java.io.Serializable;

final class Converter.IdentityConverter extends N implements Serializable {
    static final Converter.IdentityConverter INSTANCE;
    private static final long serialVersionUID;

    static {
        Converter.IdentityConverter.INSTANCE = new Converter.IdentityConverter();
    }

    private Converter.IdentityConverter() {
        super();
    }

    @Override  // com.google.common.base.N
    public N doAndThen(N n0) {
        return (N)j0.checkNotNull(n0, "otherConverter");
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return object0;
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return object0;
    }

    private Object readResolve() {
        return Converter.IdentityConverter.INSTANCE;
    }

    public Converter.IdentityConverter reverse() [...] // Inlined contents

    @Override  // com.google.common.base.N
    public N reverse() {
        return this;
    }

    @Override
    public String toString() {
        return "Converter.identity()";
    }
}

