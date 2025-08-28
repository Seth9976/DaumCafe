package com.google.android.material.color.utilities;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class QuantizerWu.Direction extends Enum {
    private static final QuantizerWu.Direction[] $VALUES;
    public static final enum QuantizerWu.Direction BLUE;
    public static final enum QuantizerWu.Direction GREEN;
    public static final enum QuantizerWu.Direction RED;

    static {
        QuantizerWu.Direction.RED = new QuantizerWu.Direction("RED", 0);
        QuantizerWu.Direction.GREEN = new QuantizerWu.Direction("GREEN", 1);
        QuantizerWu.Direction.BLUE = new QuantizerWu.Direction("BLUE", 2);
        QuantizerWu.Direction.$VALUES = new QuantizerWu.Direction[]{QuantizerWu.Direction.RED, QuantizerWu.Direction.GREEN, QuantizerWu.Direction.BLUE};
    }

    private QuantizerWu.Direction(String s, int v) {
        super(s, v);
    }

    public static QuantizerWu.Direction valueOf(String s) {
        return (QuantizerWu.Direction)Enum.valueOf(QuantizerWu.Direction.class, s);
    }

    public static QuantizerWu.Direction[] values() {
        return (QuantizerWu.Direction[])QuantizerWu.Direction.$VALUES.clone();
    }
}

