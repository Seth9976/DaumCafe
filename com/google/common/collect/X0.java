package com.google.common.collect;

import java.util.Comparator;

public abstract class x0 {
    public static final v0 a;
    public static final w0 b;
    public static final w0 c;

    static {
        x0.a = new v0();  // 初始化器: Ljava/lang/Object;-><init>()V
        x0.b = new w0(-1);
        x0.c = new w0(1);
    }

    public abstract x0 compare(double arg1, double arg2);

    public abstract x0 compare(float arg1, float arg2);

    public abstract x0 compare(int arg1, int arg2);

    public abstract x0 compare(long arg1, long arg2);

    @Deprecated
    public final x0 compare(Boolean boolean0, Boolean boolean1) {
        return this.compareFalseFirst(boolean0.booleanValue(), boolean1.booleanValue());
    }

    public abstract x0 compare(Comparable arg1, Comparable arg2);

    public abstract x0 compare(Object arg1, Object arg2, Comparator arg3);

    public abstract x0 compareFalseFirst(boolean arg1, boolean arg2);

    public abstract x0 compareTrueFirst(boolean arg1, boolean arg2);

    public abstract int result();

    public static x0 start() {
        return x0.a;
    }
}

