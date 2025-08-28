package com.google.common.util.concurrent;

import sun.misc.Unsafe;

public abstract class n {
    public static boolean a(Unsafe unsafe0, r r0, long v, Object object0, Object object1) {
        do {
            if(unsafe0.compareAndSwapObject(r0, v, object0, object1)) {
                return true;
            }
        }
        while(unsafe0.getObject(r0, v) == object0);
        return false;
    }
}

