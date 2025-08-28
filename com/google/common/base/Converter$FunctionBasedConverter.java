package com.google.common.base;

import java.io.Serializable;

final class Converter.FunctionBasedConverter extends N implements Serializable {
    private final Q backwardFunction;
    private final Q forwardFunction;

    private Converter.FunctionBasedConverter(Q q0, Q q1) {
        super();
        this.forwardFunction = (Q)j0.checkNotNull(q0);
        this.backwardFunction = (Q)j0.checkNotNull(q1);
    }

    public Converter.FunctionBasedConverter(Q q0, Q q1, M m0) {
        this(q0, q1);
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return this.backwardFunction.apply(object0);
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return this.forwardFunction.apply(object0);
    }

    // 去混淆评级： 低(30)
    @Override  // com.google.common.base.N
    public boolean equals(Object object0) {
        return object0 instanceof Converter.FunctionBasedConverter && this.forwardFunction.equals(((Converter.FunctionBasedConverter)object0).forwardFunction) && this.backwardFunction.equals(((Converter.FunctionBasedConverter)object0).backwardFunction);
    }

    @Override
    public int hashCode() {
        return this.backwardFunction.hashCode() + this.forwardFunction.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "Converter.from(" + this.forwardFunction + ", " + this.backwardFunction + ")";
    }
}

