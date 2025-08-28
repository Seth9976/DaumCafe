package com.google.common.util.concurrent;

import sun.misc.Unsafe;

public abstract class m {
    public static boolean a(Unsafe unsafe0, r r0, long v, f f0, f f1) {
        do {
            if(unsafe0.compareAndSwapObject(r0, v, f0, f1)) {
                return true;
            }
        }
        while(unsafe0.getObject(r0, v) == f0);
        return false;
    }
}

