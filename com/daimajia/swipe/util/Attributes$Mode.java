package com.daimajia.swipe.util;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Attributes.Mode extends Enum {
    private static final Attributes.Mode[] $VALUES;
    public static final enum Attributes.Mode Multiple;
    public static final enum Attributes.Mode Single;

    static {
        Attributes.Mode.Single = new Attributes.Mode("Single", 0);
        Attributes.Mode.Multiple = new Attributes.Mode("Multiple", 1);
        Attributes.Mode.$VALUES = new Attributes.Mode[]{Attributes.Mode.Single, Attributes.Mode.Multiple};
    }

    private Attributes.Mode(String s, int v) {
        super(s, v);
    }

    public static Attributes.Mode valueOf(String s) {
        return (Attributes.Mode)Enum.valueOf(Attributes.Mode.class, s);
    }

    public static Attributes.Mode[] values() {
        return (Attributes.Mode[])Attributes.Mode.$VALUES.clone();
    }
}

