package com.google.common.base;

public abstract class c0 {
    public static Object firstNonNull(Object object0, Object object1) {
        if(object0 != null) {
            return object0;
        }
        if(object1 == null) {
            throw new NullPointerException("Both parameters are null");
        }
        return object1;
    }

    public static b0 toStringHelper(Class class0) {
        return new b0(class0.getSimpleName());
    }

    public static b0 toStringHelper(Object object0) {
        return new b0(object0.getClass().getSimpleName());
    }

    public static b0 toStringHelper(String s) {
        return new b0(s);
    }
}

