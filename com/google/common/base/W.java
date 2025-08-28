package com.google.common.base;

public final class w extends H {
    public static final w b;

    static {
        w.b = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.common.base.H
    @Deprecated
    public boolean apply(Object object0) {
        return super.apply(((Character)object0));
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return Character.isLowerCase(c);
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.javaLowerCase()";
    }
}

