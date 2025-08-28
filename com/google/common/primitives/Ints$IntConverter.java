package com.google.common.primitives;

import com.google.common.base.N;
import java.io.Serializable;

final class Ints.IntConverter extends N implements Serializable {
    static final Ints.IntConverter INSTANCE = null;
    private static final long serialVersionUID = 1L;

    static {
        Ints.IntConverter.INSTANCE = new Ints.IntConverter();
    }

    private Ints.IntConverter() {
        super();
    }

    @Override  // com.google.common.base.N
    public Object doBackward(Object object0) {
        return this.doBackward(((Integer)object0));
    }

    public String doBackward(Integer integer0) {
        return integer0.toString();
    }

    public Integer doForward(String s) {
        return Integer.decode(s);
    }

    @Override  // com.google.common.base.N
    public Object doForward(Object object0) {
        return this.doForward(((String)object0));
    }

    private Object readResolve() {
        return Ints.IntConverter.INSTANCE;
    }

    @Override
    public String toString() {
        return "Ints.stringConverter()";
    }
}

