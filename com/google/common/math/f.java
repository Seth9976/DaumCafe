package com.google.common.math;

public final class f extends i {
    public static final f a;

    static {
        f.a = new f();  // 初始化器: Lcom/google/common/math/i;-><init>()V
    }

    @Override  // com.google.common.math.i
    public i inverse() {
        return this;
    }

    @Override  // com.google.common.math.i
    public boolean isHorizontal() {
        return false;
    }

    @Override  // com.google.common.math.i
    public boolean isVertical() {
        return false;
    }

    @Override  // com.google.common.math.i
    public double slope() {
        return NaN;
    }

    @Override
    public String toString() {
        return "NaN";
    }

    @Override  // com.google.common.math.i
    public double transform(double f) {
        return NaN;
    }
}

