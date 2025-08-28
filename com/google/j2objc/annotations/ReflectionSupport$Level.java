package com.google.j2objc.annotations;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ReflectionSupport.Level extends Enum {
    private static final ReflectionSupport.Level[] $VALUES;
    public static final enum ReflectionSupport.Level FULL;
    public static final enum ReflectionSupport.Level NATIVE_ONLY;

    static {
        ReflectionSupport.Level.NATIVE_ONLY = new ReflectionSupport.Level("NATIVE_ONLY", 0);
        ReflectionSupport.Level.FULL = new ReflectionSupport.Level("FULL", 1);
        ReflectionSupport.Level.$VALUES = new ReflectionSupport.Level[]{ReflectionSupport.Level.NATIVE_ONLY, ReflectionSupport.Level.FULL};
    }

    private ReflectionSupport.Level(String s, int v) {
        super(s, v);
    }

    public static ReflectionSupport.Level valueOf(String s) {
        return (ReflectionSupport.Level)Enum.valueOf(ReflectionSupport.Level.class, s);
    }

    public static ReflectionSupport.Level[] values() {
        return (ReflectionSupport.Level[])ReflectionSupport.Level.$VALUES.clone();
    }
}

