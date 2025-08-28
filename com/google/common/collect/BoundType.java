package com.google.common.collect;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class BoundType extends Enum {
    private static final BoundType[] $VALUES;
    public static final enum BoundType CLOSED;
    public static final enum BoundType OPEN;
    final boolean inclusive;

    private static BoundType[] $values() [...] // Inlined contents

    static {
        BoundType.OPEN = new BoundType("OPEN", 0, false);
        BoundType.CLOSED = new BoundType("CLOSED", 1, true);
        BoundType.$VALUES = new BoundType[]{BoundType.OPEN, BoundType.CLOSED};
    }

    private BoundType(String s, int v, boolean z) {
        super(s, v);
        this.inclusive = z;
    }

    // 去混淆评级： 低(20)
    public static BoundType forBoolean(boolean z) {
        return z ? BoundType.CLOSED : BoundType.OPEN;
    }

    public static BoundType valueOf(String s) {
        return (BoundType)Enum.valueOf(BoundType.class, s);
    }

    public static BoundType[] values() {
        return (BoundType[])BoundType.$VALUES.clone();
    }
}

