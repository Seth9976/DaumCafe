package com.google.common.base;

public final class x extends H {
    public static final x b;

    static {
        x.b = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.common.base.H
    @Deprecated
    public boolean apply(Object object0) {
        return super.apply(((Character)object0));
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return Character.isUpperCase(c);
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.javaUpperCase()";
    }
}

