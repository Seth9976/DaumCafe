package com.airbnb.lottie.model.content;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class GradientType extends Enum {
    private static final GradientType[] $VALUES;
    public static final enum GradientType LINEAR;
    public static final enum GradientType RADIAL;

    private static GradientType[] $values() [...] // Inlined contents

    static {
        GradientType.LINEAR = new GradientType("LINEAR", 0);
        GradientType.RADIAL = new GradientType("RADIAL", 1);
        GradientType.$VALUES = new GradientType[]{GradientType.LINEAR, GradientType.RADIAL};
    }

    private GradientType(String s, int v) {
        super(s, v);
    }

    public static GradientType valueOf(String s) {
        return (GradientType)Enum.valueOf(GradientType.class, s);
    }

    public static GradientType[] values() {
        return (GradientType[])GradientType.$VALUES.clone();
    }
}

