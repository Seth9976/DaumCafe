package com.google.android.material.color.utilities;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TonePolarity extends Enum {
    private static final TonePolarity[] $VALUES;
    public static final enum TonePolarity DARKER;
    public static final enum TonePolarity FARTHER;
    public static final enum TonePolarity LIGHTER;
    public static final enum TonePolarity NEARER;

    static {
        TonePolarity.DARKER = new TonePolarity("DARKER", 0);
        TonePolarity.LIGHTER = new TonePolarity("LIGHTER", 1);
        TonePolarity.NEARER = new TonePolarity("NEARER", 2);
        TonePolarity.FARTHER = new TonePolarity("FARTHER", 3);
        TonePolarity.$VALUES = new TonePolarity[]{TonePolarity.DARKER, TonePolarity.LIGHTER, TonePolarity.NEARER, TonePolarity.FARTHER};
    }

    private TonePolarity(String s, int v) {
        super(s, v);
    }

    public static TonePolarity valueOf(String s) {
        return (TonePolarity)Enum.valueOf(TonePolarity.class, s);
    }

    public static TonePolarity[] values() {
        return (TonePolarity[])TonePolarity.$VALUES.clone();
    }
}

