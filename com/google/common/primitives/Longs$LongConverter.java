package com.google.common.primitives;

import com.google.common.base.N;
import java.io.Serializable;

final class Longs.LongConverter extends N implements Serializable {
    static final Longs.LongConverter INSTANCE = null;
    private static final long serialVersionUID = 1L;

    static {
        Longs.LongConverter.INSTANCE = new Longs.LongConverter();
    }

    private Longs.LongConverter() {
        super();
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return this.doBackward(((Long)object0));
    }

    public String doBackward(Long long0) {
        return long0.toString();
    }

    public Long doForward(String s) {
        return Long.decode(s);
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return this.doForward(((String)object0));
    }

    private Object readResolve() {
        return Longs.LongConverter.INSTANCE;
    }

    @Override
    public String toString() {
        return "Longs.stringConverter()";
    }
}

