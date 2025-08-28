package com.airbnb.lottie.model.content;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PolystarShape.Type extends Enum {
    private static final PolystarShape.Type[] $VALUES;
    public static final enum PolystarShape.Type POLYGON;
    public static final enum PolystarShape.Type STAR;
    private final int value;

    private static PolystarShape.Type[] $values() [...] // Inlined contents

    static {
        PolystarShape.Type.STAR = new PolystarShape.Type("STAR", 0, 1);
        PolystarShape.Type.POLYGON = new PolystarShape.Type("POLYGON", 1, 2);
        PolystarShape.Type.$VALUES = new PolystarShape.Type[]{PolystarShape.Type.STAR, PolystarShape.Type.POLYGON};
    }

    private PolystarShape.Type(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static PolystarShape.Type forValue(int v) {
        PolystarShape.Type[] arr_polystarShape$Type = PolystarShape.Type.values();
        for(int v1 = 0; v1 < arr_polystarShape$Type.length; ++v1) {
            PolystarShape.Type polystarShape$Type0 = arr_polystarShape$Type[v1];
            if(polystarShape$Type0.value == v) {
                return polystarShape$Type0;
            }
        }
        return null;
    }

    public static PolystarShape.Type valueOf(String s) {
        return (PolystarShape.Type)Enum.valueOf(PolystarShape.Type.class, s);
    }

    public static PolystarShape.Type[] values() {
        return (PolystarShape.Type[])PolystarShape.Type.$VALUES.clone();
    }
}

