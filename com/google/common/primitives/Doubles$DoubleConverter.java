package com.google.common.primitives;

import com.google.common.base.N;
import java.io.Serializable;

final class Doubles.DoubleConverter extends N implements Serializable {
    static final Doubles.DoubleConverter INSTANCE = null;
    private static final long serialVersionUID = 1L;

    static {
        Doubles.DoubleConverter.INSTANCE = new Doubles.DoubleConverter();
    }

    private Doubles.DoubleConverter() {
        super();
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return this.doBackward(((Double)object0));
    }

    public String doBackward(Double double0) {
        return double0.toString();
    }

    public Double doForward(String s) {
        return Double.valueOf(s);
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return this.doForward(((String)object0));
    }

    private Object readResolve() {
        return Doubles.DoubleConverter.INSTANCE;
    }

    @Override
    public String toString() {
        return "Doubles.stringConverter()";
    }
}

