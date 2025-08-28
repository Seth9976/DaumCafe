package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OnSwipe.Boundary extends Enum {
    private static final OnSwipe.Boundary[] $VALUES;
    public static final enum OnSwipe.Boundary BOUNCE_BOTH;
    public static final enum OnSwipe.Boundary BOUNCE_END;
    public static final enum OnSwipe.Boundary BOUNCE_START;
    public static final enum OnSwipe.Boundary OVERSHOOT;

    private static OnSwipe.Boundary[] $values() [...] // Inlined contents

    static {
        OnSwipe.Boundary.OVERSHOOT = new OnSwipe.Boundary("OVERSHOOT", 0);
        OnSwipe.Boundary.BOUNCE_START = new OnSwipe.Boundary("BOUNCE_START", 1);
        OnSwipe.Boundary.BOUNCE_END = new OnSwipe.Boundary("BOUNCE_END", 2);
        OnSwipe.Boundary.BOUNCE_BOTH = new OnSwipe.Boundary("BOUNCE_BOTH", 3);
        OnSwipe.Boundary.$VALUES = new OnSwipe.Boundary[]{OnSwipe.Boundary.OVERSHOOT, OnSwipe.Boundary.BOUNCE_START, OnSwipe.Boundary.BOUNCE_END, OnSwipe.Boundary.BOUNCE_BOTH};
    }

    private OnSwipe.Boundary(String s, int v) {
        super(s, v);
    }

    public static OnSwipe.Boundary valueOf(String s) {
        return (OnSwipe.Boundary)Enum.valueOf(OnSwipe.Boundary.class, s);
    }

    public static OnSwipe.Boundary[] values() {
        return (OnSwipe.Boundary[])OnSwipe.Boundary.$VALUES.clone();
    }
}

