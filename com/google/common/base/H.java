package com.google.common.base;

public final class h extends y {
    public static final h c;

    static {
        h.c = new h("CharMatcher.ascii()");  // 初始化器: Lcom/google/common/base/y;-><init>(Ljava/lang/String;)V
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return c <= 0x7F;
    }
}

