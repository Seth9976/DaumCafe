package com.google.common.collect;

import com.google.common.base.z;

class Ordering.IncomparableValueException extends ClassCastException {
    private static final long serialVersionUID;
    final Object value;

    public Ordering.IncomparableValueException(Object object0) {
        String s = String.valueOf(object0);
        super(z.k(s.length() + 22, "Cannot compare value: ", s));
        this.value = object0;
    }
}

