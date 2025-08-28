package com.google.common.primitives;

import com.google.common.base.N;
import java.io.Serializable;

final class Shorts.ShortConverter extends N implements Serializable {
    static final Shorts.ShortConverter INSTANCE = null;
    private static final long serialVersionUID = 1L;

    static {
        Shorts.ShortConverter.INSTANCE = new Shorts.ShortConverter();
    }

    private Shorts.ShortConverter() {
        super();
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return this.doBackward(((Short)object0));
    }

    public String doBackward(Short short0) {
        return short0.toString();
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return this.doForward(((String)object0));
    }

    public Short doForward(String s) {
        return Short.decode(s);
    }

    private Object readResolve() {
        return Shorts.ShortConverter.INSTANCE;
    }

    @Override
    public String toString() {
        return "Shorts.stringConverter()";
    }
}

