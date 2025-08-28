package com.google.common.base;

import java.util.Arrays;

public final class f extends y {
    public static final f c;

    static {
        f.c = new f("CharMatcher.any()");  // 初始化器: Lcom/google/common/base/y;-><init>(Ljava/lang/String;)V
    }

    @Override  // com.google.common.base.H
    public H and(H h0) {
        return (H)j0.checkNotNull(h0);
    }

    @Override  // com.google.common.base.H
    public String collapseFrom(CharSequence charSequence0, char c) {
        return charSequence0.length() == 0 ? "" : String.valueOf(c);
    }

    @Override  // com.google.common.base.H
    public int countIn(CharSequence charSequence0) {
        return charSequence0.length();
    }

    @Override  // com.google.common.base.H
    public int indexIn(CharSequence charSequence0) {
        return charSequence0.length() == 0 ? -1 : 0;
    }

    @Override  // com.google.common.base.H
    public int indexIn(CharSequence charSequence0, int v) {
        int v1 = charSequence0.length();
        j0.checkPositionIndex(v, v1);
        return v == v1 ? -1 : v;
    }

    @Override  // com.google.common.base.H
    public int lastIndexIn(CharSequence charSequence0) {
        return charSequence0.length() - 1;
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        return true;
    }

    @Override  // com.google.common.base.H
    public boolean matchesAllOf(CharSequence charSequence0) {
        j0.checkNotNull(charSequence0);
        return true;
    }

    @Override  // com.google.common.base.H
    public boolean matchesNoneOf(CharSequence charSequence0) {
        return charSequence0.length() == 0;
    }

    @Override  // com.google.common.base.l
    public H negate() {
        return H.none();
    }

    @Override  // com.google.common.base.H
    public H or(H h0) {
        j0.checkNotNull(h0);
        return this;
    }

    @Override  // com.google.common.base.H
    public String removeFrom(CharSequence charSequence0) {
        j0.checkNotNull(charSequence0);
        return "";
    }

    @Override  // com.google.common.base.H
    public String replaceFrom(CharSequence charSequence0, char c) {
        char[] arr_c = new char[charSequence0.length()];
        Arrays.fill(arr_c, c);
        return new String(arr_c);
    }

    @Override  // com.google.common.base.H
    public String replaceFrom(CharSequence charSequence0, CharSequence charSequence1) {
        int v = charSequence0.length();
        StringBuilder stringBuilder0 = new StringBuilder(charSequence1.length() * v);
        for(int v1 = 0; v1 < charSequence0.length(); ++v1) {
            stringBuilder0.append(charSequence1);
        }
        return stringBuilder0.toString();
    }

    @Override  // com.google.common.base.H
    public String trimFrom(CharSequence charSequence0) {
        j0.checkNotNull(charSequence0);
        return "";
    }
}

