package com.google.common.collect;

import java.util.Comparator;

public final class r5 implements Comparator {
    public static final r5 b;

    static {
        r5.b = new r5();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public int compare(i5 i50, i5 i51) {
        return i51.getCount() - i50.getCount();
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((i5)object0), ((i5)object1));
    }
}

