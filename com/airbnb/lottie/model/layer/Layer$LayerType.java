package com.airbnb.lottie.model.layer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Layer.LayerType extends Enum {
    private static final Layer.LayerType[] $VALUES;
    public static final enum Layer.LayerType IMAGE;
    public static final enum Layer.LayerType NULL;
    public static final enum Layer.LayerType PRE_COMP;
    public static final enum Layer.LayerType SHAPE;
    public static final enum Layer.LayerType SOLID;
    public static final enum Layer.LayerType TEXT;
    public static final enum Layer.LayerType UNKNOWN;

    private static Layer.LayerType[] $values() [...] // Inlined contents

    static {
        Layer.LayerType.PRE_COMP = new Layer.LayerType("PRE_COMP", 0);
        Layer.LayerType.SOLID = new Layer.LayerType("SOLID", 1);
        Layer.LayerType.IMAGE = new Layer.LayerType("IMAGE", 2);
        Layer.LayerType.NULL = new Layer.LayerType("NULL", 3);
        Layer.LayerType.SHAPE = new Layer.LayerType("SHAPE", 4);
        Layer.LayerType.TEXT = new Layer.LayerType("TEXT", 5);
        Layer.LayerType.UNKNOWN = new Layer.LayerType("UNKNOWN", 6);
        Layer.LayerType.$VALUES = new Layer.LayerType[]{Layer.LayerType.PRE_COMP, Layer.LayerType.SOLID, Layer.LayerType.IMAGE, Layer.LayerType.NULL, Layer.LayerType.SHAPE, Layer.LayerType.TEXT, Layer.LayerType.UNKNOWN};
    }

    private Layer.LayerType(String s, int v) {
        super(s, v);
    }

    public static Layer.LayerType valueOf(String s) {
        return (Layer.LayerType)Enum.valueOf(Layer.LayerType.class, s);
    }

    public static Layer.LayerType[] values() {
        return (Layer.LayerType[])Layer.LayerType.$VALUES.clone();
    }
}

