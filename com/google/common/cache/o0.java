package com.google.common.cache;

import com.google.common.base.E0;

public abstract class o0 {
    public static final E0 a;

    static {
        m0 m00;
        try {
            new LongAdder();
            m00 = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        catch(Throwable unused_ex) {
            m00 = new n0();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        o0.a = m00;
    }

    public static l0 create() {
        return (l0)o0.a.get();
    }
}

