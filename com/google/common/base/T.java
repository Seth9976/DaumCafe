package com.google.common.base;

public final class t extends y {
    public static final t c;

    static {
        t.c = new t("CharMatcher.javaIsoControl()");  // 初始化器: Lcom/google/common/base/y;-><init>(Ljava/lang/String;)V
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return c <= 0x1F || c >= 0x7F && c <= 0x9F;
    }
}

