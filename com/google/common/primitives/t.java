package com.google.common.primitives;

import java.util.Comparator;
import java.util.Objects;

public abstract class t {
    public static final Comparator a;

    static {
        Comparator comparator0;
        try {
            Object[] arr_object = Class.forName((t.class.getName() + "$UnsafeComparator")).getEnumConstants();
            Objects.requireNonNull(arr_object);
            comparator0 = (Comparator)arr_object[0];
        }
        catch(Throwable unused_ex) {
            comparator0 = UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.INSTANCE;
        }
        t.a = comparator0;
    }
}

