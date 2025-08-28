package com.airbnb.lottie.model.content;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Mask.MaskMode extends Enum {
    private static final Mask.MaskMode[] $VALUES;
    public static final enum Mask.MaskMode MASK_MODE_ADD;
    public static final enum Mask.MaskMode MASK_MODE_INTERSECT;
    public static final enum Mask.MaskMode MASK_MODE_NONE;
    public static final enum Mask.MaskMode MASK_MODE_SUBTRACT;

    private static Mask.MaskMode[] $values() [...] // Inlined contents

    static {
        Mask.MaskMode.MASK_MODE_ADD = new Mask.MaskMode("MASK_MODE_ADD", 0);
        Mask.MaskMode.MASK_MODE_SUBTRACT = new Mask.MaskMode("MASK_MODE_SUBTRACT", 1);
        Mask.MaskMode.MASK_MODE_INTERSECT = new Mask.MaskMode("MASK_MODE_INTERSECT", 2);
        Mask.MaskMode.MASK_MODE_NONE = new Mask.MaskMode("MASK_MODE_NONE", 3);
        Mask.MaskMode.$VALUES = new Mask.MaskMode[]{Mask.MaskMode.MASK_MODE_ADD, Mask.MaskMode.MASK_MODE_SUBTRACT, Mask.MaskMode.MASK_MODE_INTERSECT, Mask.MaskMode.MASK_MODE_NONE};
    }

    private Mask.MaskMode(String s, int v) {
        super(s, v);
    }

    public static Mask.MaskMode valueOf(String s) {
        return (Mask.MaskMode)Enum.valueOf(Mask.MaskMode.class, s);
    }

    public static Mask.MaskMode[] values() {
        return (Mask.MaskMode[])Mask.MaskMode.$VALUES.clone();
    }
}

