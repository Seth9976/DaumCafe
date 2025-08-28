package com.google.common.collect;

import java.util.Iterator;

public abstract class O1 {
    public static int a(int v, int v1) {
        if(v1 < 0) {
            throw new AssertionError("cannot store more than MAX_VALUE elements");
        }
        int v2 = v + (v >> 1) + 1 >= v1 ? v + (v >> 1) + 1 : Integer.highestOneBit(v1 - 1) << 1;
        return v2 >= 0 ? v2 : 0x7FFFFFFF;
    }

    public abstract O1 add(Object arg1);

    public O1 add(Object[] arr_object) {
        for(int v = 0; v < arr_object.length; ++v) {
            this.add(arr_object[v]);
        }
        return this;
    }

    public O1 addAll(Iterable iterable0) {
        for(Object object0: iterable0) {
            this.add(object0);
        }
        return this;
    }

    public O1 addAll(Iterator iterator0) {
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.add(object0);
        }
        return this;
    }

    public abstract ImmutableCollection build();
}

