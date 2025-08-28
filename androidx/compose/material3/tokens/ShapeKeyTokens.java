package androidx.compose.material3.tokens;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Landroidx/compose/material3/tokens/ShapeKeyTokens;", "", "(Ljava/lang/String;I)V", "CornerExtraLarge", "CornerExtraLargeTop", "CornerExtraSmall", "CornerExtraSmallTop", "CornerFull", "CornerLarge", "CornerLargeEnd", "CornerLargeTop", "CornerMedium", "CornerNone", "CornerSmall", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class ShapeKeyTokens extends Enum {
    private static final ShapeKeyTokens[] $VALUES;
    public static final enum ShapeKeyTokens CornerExtraLarge;
    public static final enum ShapeKeyTokens CornerExtraLargeTop;
    public static final enum ShapeKeyTokens CornerExtraSmall;
    public static final enum ShapeKeyTokens CornerExtraSmallTop;
    public static final enum ShapeKeyTokens CornerFull;
    public static final enum ShapeKeyTokens CornerLarge;
    public static final enum ShapeKeyTokens CornerLargeEnd;
    public static final enum ShapeKeyTokens CornerLargeTop;
    public static final enum ShapeKeyTokens CornerMedium;
    public static final enum ShapeKeyTokens CornerNone;
    public static final enum ShapeKeyTokens CornerSmall;

    private static final ShapeKeyTokens[] $values() [...] // Inlined contents

    static {
        ShapeKeyTokens.CornerExtraLarge = new ShapeKeyTokens("CornerExtraLarge", 0);
        ShapeKeyTokens.CornerExtraLargeTop = new ShapeKeyTokens("CornerExtraLargeTop", 1);
        ShapeKeyTokens.CornerExtraSmall = new ShapeKeyTokens("CornerExtraSmall", 2);
        ShapeKeyTokens.CornerExtraSmallTop = new ShapeKeyTokens("CornerExtraSmallTop", 3);
        ShapeKeyTokens.CornerFull = new ShapeKeyTokens("CornerFull", 4);
        ShapeKeyTokens.CornerLarge = new ShapeKeyTokens("CornerLarge", 5);
        ShapeKeyTokens.CornerLargeEnd = new ShapeKeyTokens("CornerLargeEnd", 6);
        ShapeKeyTokens.CornerLargeTop = new ShapeKeyTokens("CornerLargeTop", 7);
        ShapeKeyTokens.CornerMedium = new ShapeKeyTokens("CornerMedium", 8);
        ShapeKeyTokens.CornerNone = new ShapeKeyTokens("CornerNone", 9);
        ShapeKeyTokens.CornerSmall = new ShapeKeyTokens("CornerSmall", 10);
        ShapeKeyTokens.$VALUES = new ShapeKeyTokens[]{ShapeKeyTokens.CornerExtraLarge, ShapeKeyTokens.CornerExtraLargeTop, ShapeKeyTokens.CornerExtraSmall, ShapeKeyTokens.CornerExtraSmallTop, ShapeKeyTokens.CornerFull, ShapeKeyTokens.CornerLarge, ShapeKeyTokens.CornerLargeEnd, ShapeKeyTokens.CornerLargeTop, ShapeKeyTokens.CornerMedium, ShapeKeyTokens.CornerNone, ShapeKeyTokens.CornerSmall};
    }

    private ShapeKeyTokens(String s, int v) {
        super(s, v);
    }

    public static ShapeKeyTokens valueOf(String s) {
        return (ShapeKeyTokens)Enum.valueOf(ShapeKeyTokens.class, s);
    }

    public static ShapeKeyTokens[] values() {
        return (ShapeKeyTokens[])ShapeKeyTokens.$VALUES.clone();
    }
}

