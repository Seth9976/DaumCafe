package com.google.common.primitives;

import com.google.common.base.N;
import java.io.Serializable;

final class Floats.FloatConverter extends N implements Serializable {
    static final Floats.FloatConverter INSTANCE = null;
    private static final long serialVersionUID = 1L;

    static {
        Floats.FloatConverter.INSTANCE = new Floats.FloatConverter();
    }

    private Floats.FloatConverter() {
        super();
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return this.doBackward(((Float)object0));
    }

    public String doBackward(Float float0) {
        return float0.toString();
    }

    public Float doForward(String s) {
        return Float.valueOf(s);
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return this.doForward(((String)object0));
    }

    private Object readResolve() {
        return Floats.FloatConverter.INSTANCE;
    }

    @Override
    public String toString() {
        return "Floats.stringConverter()";
    }
}

