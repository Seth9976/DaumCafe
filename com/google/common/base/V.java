package com.google.common.base;

public final class v extends H {
    public static final v b;

    static {
        v.b = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.common.base.H
    @Deprecated
    public boolean apply(Object object0) {
        return super.apply(((Character)object0));
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return Character.isLetterOrDigit(c);
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.javaLetterOrDigit()";
    }
}

