package net.daum.android.cafe.util;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class CommentAppearanceSpanBuilder.GRAVITY extends Enum {
    private static final CommentAppearanceSpanBuilder.GRAVITY[] $VALUES;
    public static final enum CommentAppearanceSpanBuilder.GRAVITY BOTTOM;
    public static final enum CommentAppearanceSpanBuilder.GRAVITY CENTER;
    public static final enum CommentAppearanceSpanBuilder.GRAVITY TOP;

    private static CommentAppearanceSpanBuilder.GRAVITY[] $values() [...] // Inlined contents

    static {
        CommentAppearanceSpanBuilder.GRAVITY.TOP = new CommentAppearanceSpanBuilder.GRAVITY("TOP", 0);
        CommentAppearanceSpanBuilder.GRAVITY.CENTER = new CommentAppearanceSpanBuilder.GRAVITY("CENTER", 1);
        CommentAppearanceSpanBuilder.GRAVITY.BOTTOM = new CommentAppearanceSpanBuilder.GRAVITY("BOTTOM", 2);
        CommentAppearanceSpanBuilder.GRAVITY.$VALUES = new CommentAppearanceSpanBuilder.GRAVITY[]{CommentAppearanceSpanBuilder.GRAVITY.TOP, CommentAppearanceSpanBuilder.GRAVITY.CENTER, CommentAppearanceSpanBuilder.GRAVITY.BOTTOM};
    }

    private CommentAppearanceSpanBuilder.GRAVITY(String s, int v) {
        super(s, v);
    }

    public static CommentAppearanceSpanBuilder.GRAVITY valueOf(String s) {
        return (CommentAppearanceSpanBuilder.GRAVITY)Enum.valueOf(CommentAppearanceSpanBuilder.GRAVITY.class, s);
    }

    public static CommentAppearanceSpanBuilder.GRAVITY[] values() {
        return (CommentAppearanceSpanBuilder.GRAVITY[])CommentAppearanceSpanBuilder.GRAVITY.$VALUES.clone();
    }
}

