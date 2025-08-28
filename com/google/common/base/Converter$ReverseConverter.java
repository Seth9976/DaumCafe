package com.google.common.base;

import java.io.Serializable;

final class Converter.ReverseConverter extends N implements Serializable {
    final N original;
    private static final long serialVersionUID;

    public Converter.ReverseConverter(N n0) {
        super();
        this.original = n0;
    }

    @Override  // com.google.common.base.N
    public Object correctedDoBackward(Object object0) {
        return this.original.correctedDoForward(object0);
    }

    @Override  // com.google.common.base.N
    public Object correctedDoForward(Object object0) {
        return this.original.correctedDoBackward(object0);
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        throw new AssertionError();
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        throw new AssertionError();
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.common.base.N
    public boolean equals(Object object0) {
        return object0 instanceof Converter.ReverseConverter ? this.original.equals(((Converter.ReverseConverter)object0).original) : false;
    }

    @Override
    public int hashCode() {
        return ~this.original.hashCode();
    }

    @Override  // com.google.common.base.N
    public N reverse() {
        return this.original;
    }

    @Override
    public String toString() {
        String s = String.valueOf(this.original);
        return z.k(s.length() + 10, s, ".reverse()");
    }
}

