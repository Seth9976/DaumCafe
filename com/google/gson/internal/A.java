package com.google.gson.internal;

public abstract class a {
    public static void checkArgument(boolean z) {
        if(!z) {
            throw new IllegalArgumentException();
        }
    }

    @Deprecated
    public static Object checkNotNull(Object object0) {
        object0.getClass();
        return object0;
    }
}

