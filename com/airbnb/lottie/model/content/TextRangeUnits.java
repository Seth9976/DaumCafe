package com.airbnb.lottie.model.content;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TextRangeUnits extends Enum {
    private static final TextRangeUnits[] $VALUES;
    public static final enum TextRangeUnits INDEX;
    public static final enum TextRangeUnits PERCENT;

    private static TextRangeUnits[] $values() [...] // Inlined contents

    static {
        TextRangeUnits.PERCENT = new TextRangeUnits("PERCENT", 0);
        TextRangeUnits.INDEX = new TextRangeUnits("INDEX", 1);
        TextRangeUnits.$VALUES = new TextRangeUnits[]{TextRangeUnits.PERCENT, TextRangeUnits.INDEX};
    }

    private TextRangeUnits(String s, int v) {
        super(s, v);
    }

    public static TextRangeUnits valueOf(String s) {
        return (TextRangeUnits)Enum.valueOf(TextRangeUnits.class, s);
    }

    public static TextRangeUnits[] values() {
        return (TextRangeUnits[])TextRangeUnits.$VALUES.clone();
    }
}

