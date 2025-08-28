package com.google.common.util.concurrent;

import sun.misc.Unsafe;

public abstract class l {
    public static boolean a(Unsafe unsafe0, r r0, long v, q q0, q q1) {
        do {
            if(unsafe0.compareAndSwapObject(r0, v, q0, q1)) {
                return true;
            }
        }
        while(unsafe0.getObject(r0, v) == q0);
        return false;
    }
}

