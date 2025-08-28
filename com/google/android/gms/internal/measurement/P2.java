package com.google.android.gms.internal.measurement;

public abstract class p2 {
    public static r2 a;

    public static s2 zza() {
        Class class0 = p2.class;
        __monitor_enter(class0);
        try {
            if(p2.a == null) {
                r2 r20 = new r2();
                Class class1 = p2.class;
                __monitor_enter(class1);
                try {
                    if(p2.a != null) {
                        throw new IllegalStateException("init() already called");
                    }
                    p2.a = r20;
                }
                catch(Throwable throwable1) {
                    __monitor_exit(class1);
                    throw throwable1;
                }
                __monitor_exit(class1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return p2.a;
    }
}

