package com.google.android.material.color.utilities;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Variant extends Enum {
    private static final Variant[] $VALUES;
    public static final enum Variant CONTENT;
    public static final enum Variant EXPRESSIVE;
    public static final enum Variant FIDELITY;
    public static final enum Variant FRUIT_SALAD;
    public static final enum Variant MONOCHROME;
    public static final enum Variant NEUTRAL;
    public static final enum Variant RAINBOW;
    public static final enum Variant TONAL_SPOT;
    public static final enum Variant VIBRANT;

    static {
        Variant.MONOCHROME = new Variant("MONOCHROME", 0);
        Variant.NEUTRAL = new Variant("NEUTRAL", 1);
        Variant.TONAL_SPOT = new Variant("TONAL_SPOT", 2);
        Variant.VIBRANT = new Variant("VIBRANT", 3);
        Variant.EXPRESSIVE = new Variant("EXPRESSIVE", 4);
        Variant.FIDELITY = new Variant("FIDELITY", 5);
        Variant.CONTENT = new Variant("CONTENT", 6);
        Variant.RAINBOW = new Variant("RAINBOW", 7);
        Variant.FRUIT_SALAD = new Variant("FRUIT_SALAD", 8);
        Variant.$VALUES = new Variant[]{Variant.MONOCHROME, Variant.NEUTRAL, Variant.TONAL_SPOT, Variant.VIBRANT, Variant.EXPRESSIVE, Variant.FIDELITY, Variant.CONTENT, Variant.RAINBOW, Variant.FRUIT_SALAD};
    }

    private Variant(String s, int v) {
        super(s, v);
    }

    public static Variant valueOf(String s) {
        return (Variant)Enum.valueOf(Variant.class, s);
    }

    public static Variant[] values() {
        return (Variant[])Variant.$VALUES.clone();
    }
}

