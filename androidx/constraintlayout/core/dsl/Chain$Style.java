package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Chain.Style extends Enum {
    private static final Chain.Style[] $VALUES;
    public static final enum Chain.Style PACKED;
    public static final enum Chain.Style SPREAD;
    public static final enum Chain.Style SPREAD_INSIDE;

    private static Chain.Style[] $values() [...] // Inlined contents

    static {
        Chain.Style.PACKED = new Chain.Style("PACKED", 0);
        Chain.Style.SPREAD = new Chain.Style("SPREAD", 1);
        Chain.Style.SPREAD_INSIDE = new Chain.Style("SPREAD_INSIDE", 2);
        Chain.Style.$VALUES = new Chain.Style[]{Chain.Style.PACKED, Chain.Style.SPREAD, Chain.Style.SPREAD_INSIDE};
    }

    private Chain.Style(String s, int v) {
        super(s, v);
    }

    public static Chain.Style valueOf(String s) {
        return (Chain.Style)Enum.valueOf(Chain.Style.class, s);
    }

    public static Chain.Style[] values() {
        return (Chain.Style[])Chain.Style.$VALUES.clone();
    }
}

