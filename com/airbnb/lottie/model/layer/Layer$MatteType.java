package com.airbnb.lottie.model.layer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Layer.MatteType extends Enum {
    private static final Layer.MatteType[] $VALUES;
    public static final enum Layer.MatteType ADD;
    public static final enum Layer.MatteType INVERT;
    public static final enum Layer.MatteType LUMA;
    public static final enum Layer.MatteType LUMA_INVERTED;
    public static final enum Layer.MatteType NONE;
    public static final enum Layer.MatteType UNKNOWN;

    private static Layer.MatteType[] $values() [...] // Inlined contents

    static {
        Layer.MatteType.NONE = new Layer.MatteType("NONE", 0);
        Layer.MatteType.ADD = new Layer.MatteType("ADD", 1);
        Layer.MatteType.INVERT = new Layer.MatteType("INVERT", 2);
        Layer.MatteType.LUMA = new Layer.MatteType("LUMA", 3);
        Layer.MatteType.LUMA_INVERTED = new Layer.MatteType("LUMA_INVERTED", 4);
        Layer.MatteType.UNKNOWN = new Layer.MatteType("UNKNOWN", 5);
        Layer.MatteType.$VALUES = new Layer.MatteType[]{Layer.MatteType.NONE, Layer.MatteType.ADD, Layer.MatteType.INVERT, Layer.MatteType.LUMA, Layer.MatteType.LUMA_INVERTED, Layer.MatteType.UNKNOWN};
    }

    private Layer.MatteType(String s, int v) {
        super(s, v);
    }

    public static Layer.MatteType valueOf(String s) {
        return (Layer.MatteType)Enum.valueOf(Layer.MatteType.class, s);
    }

    public static Layer.MatteType[] values() {
        return (Layer.MatteType[])Layer.MatteType.$VALUES.clone();
    }
}

