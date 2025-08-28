package net.daum.android.cafe.util;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class CafeTextBuilder.AlignedImageSpan.VerticalAlign extends Enum {
    private static final CafeTextBuilder.AlignedImageSpan.VerticalAlign[] $VALUES;
    public static final enum CafeTextBuilder.AlignedImageSpan.VerticalAlign BOTTOM;
    public static final enum CafeTextBuilder.AlignedImageSpan.VerticalAlign CENTER;
    public static final enum CafeTextBuilder.AlignedImageSpan.VerticalAlign TOP;

    private static CafeTextBuilder.AlignedImageSpan.VerticalAlign[] $values() [...] // Inlined contents

    static {
        CafeTextBuilder.AlignedImageSpan.VerticalAlign.TOP = new CafeTextBuilder.AlignedImageSpan.VerticalAlign("TOP", 0);
        CafeTextBuilder.AlignedImageSpan.VerticalAlign.CENTER = new CafeTextBuilder.AlignedImageSpan.VerticalAlign("CENTER", 1);
        CafeTextBuilder.AlignedImageSpan.VerticalAlign.BOTTOM = new CafeTextBuilder.AlignedImageSpan.VerticalAlign("BOTTOM", 2);
        CafeTextBuilder.AlignedImageSpan.VerticalAlign.$VALUES = new CafeTextBuilder.AlignedImageSpan.VerticalAlign[]{CafeTextBuilder.AlignedImageSpan.VerticalAlign.TOP, CafeTextBuilder.AlignedImageSpan.VerticalAlign.CENTER, CafeTextBuilder.AlignedImageSpan.VerticalAlign.BOTTOM};
    }

    private CafeTextBuilder.AlignedImageSpan.VerticalAlign(String s, int v) {
        super(s, v);
    }

    public static CafeTextBuilder.AlignedImageSpan.VerticalAlign valueOf(String s) {
        return (CafeTextBuilder.AlignedImageSpan.VerticalAlign)Enum.valueOf(CafeTextBuilder.AlignedImageSpan.VerticalAlign.class, s);
    }

    public static CafeTextBuilder.AlignedImageSpan.VerticalAlign[] values() {
        return (CafeTextBuilder.AlignedImageSpan.VerticalAlign[])CafeTextBuilder.AlignedImageSpan.VerticalAlign.$VALUES.clone();
    }
}

