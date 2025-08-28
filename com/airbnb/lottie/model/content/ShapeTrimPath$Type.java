package com.airbnb.lottie.model.content;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ShapeTrimPath.Type extends Enum {
    private static final ShapeTrimPath.Type[] $VALUES;
    public static final enum ShapeTrimPath.Type INDIVIDUALLY;
    public static final enum ShapeTrimPath.Type SIMULTANEOUSLY;

    private static ShapeTrimPath.Type[] $values() [...] // Inlined contents

    static {
        ShapeTrimPath.Type.SIMULTANEOUSLY = new ShapeTrimPath.Type("SIMULTANEOUSLY", 0);
        ShapeTrimPath.Type.INDIVIDUALLY = new ShapeTrimPath.Type("INDIVIDUALLY", 1);
        ShapeTrimPath.Type.$VALUES = new ShapeTrimPath.Type[]{ShapeTrimPath.Type.SIMULTANEOUSLY, ShapeTrimPath.Type.INDIVIDUALLY};
    }

    private ShapeTrimPath.Type(String s, int v) {
        super(s, v);
    }

    public static ShapeTrimPath.Type forId(int v) {
        switch(v) {
            case 1: {
                return ShapeTrimPath.Type.SIMULTANEOUSLY;
            }
            case 2: {
                return ShapeTrimPath.Type.INDIVIDUALLY;
            }
            default: {
                throw new IllegalArgumentException("Unknown trim path type " + v);
            }
        }
    }

    public static ShapeTrimPath.Type valueOf(String s) {
        return (ShapeTrimPath.Type)Enum.valueOf(ShapeTrimPath.Type.class, s);
    }

    public static ShapeTrimPath.Type[] values() {
        return (ShapeTrimPath.Type[])ShapeTrimPath.Type.$VALUES.clone();
    }
}

