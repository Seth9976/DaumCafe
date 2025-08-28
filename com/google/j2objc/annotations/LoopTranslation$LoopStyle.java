package com.google.j2objc.annotations;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LoopTranslation.LoopStyle extends Enum {
    private static final LoopTranslation.LoopStyle[] $VALUES;
    public static final enum LoopTranslation.LoopStyle FAST_ENUMERATION;
    public static final enum LoopTranslation.LoopStyle JAVA_ITERATOR;

    static {
        LoopTranslation.LoopStyle.JAVA_ITERATOR = new LoopTranslation.LoopStyle("JAVA_ITERATOR", 0);
        LoopTranslation.LoopStyle.FAST_ENUMERATION = new LoopTranslation.LoopStyle("FAST_ENUMERATION", 1);
        LoopTranslation.LoopStyle.$VALUES = new LoopTranslation.LoopStyle[]{LoopTranslation.LoopStyle.JAVA_ITERATOR, LoopTranslation.LoopStyle.FAST_ENUMERATION};
    }

    private LoopTranslation.LoopStyle(String s, int v) {
        super(s, v);
    }

    public static LoopTranslation.LoopStyle valueOf(String s) {
        return (LoopTranslation.LoopStyle)Enum.valueOf(LoopTranslation.LoopStyle.class, s);
    }

    public static LoopTranslation.LoopStyle[] values() {
        return (LoopTranslation.LoopStyle[])LoopTranslation.LoopStyle.$VALUES.clone();
    }
}

