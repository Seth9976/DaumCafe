package com.google.common.base;

public final class j extends H {
    public static final j b;

    static {
        j.b = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // com.google.common.base.H
    @Deprecated
    public boolean apply(Object object0) {
        return super.apply(((Character)object0));
    }

    @Override  // com.google.common.base.H
    public boolean matches(char c) {
        switch(c) {
            case 0x2007: {
                return false;
            }
            case 0x20: 
            case 0x85: 
            case 5760: 
            case 0x2028: 
            case 0x2029: 
            case 0x205F: 
            case 0x3000: {
                return true;
            }
            default: {
                return c == 9 || c == 10 || c == 11 || c == 12 || c == 13 || c >= 0x2000 && c <= 0x200A;
            }
        }
    }

    @Override  // com.google.common.base.H
    public String toString() {
        return "CharMatcher.breakingWhitespace()";
    }
}

