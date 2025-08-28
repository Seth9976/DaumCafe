package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OnSwipe.Mode extends Enum {
    private static final OnSwipe.Mode[] $VALUES;
    public static final enum OnSwipe.Mode SPRING;
    public static final enum OnSwipe.Mode VELOCITY;

    private static OnSwipe.Mode[] $values() [...] // Inlined contents

    static {
        OnSwipe.Mode.VELOCITY = new OnSwipe.Mode("VELOCITY", 0);
        OnSwipe.Mode.SPRING = new OnSwipe.Mode("SPRING", 1);
        OnSwipe.Mode.$VALUES = new OnSwipe.Mode[]{OnSwipe.Mode.VELOCITY, OnSwipe.Mode.SPRING};
    }

    private OnSwipe.Mode(String s, int v) {
        super(s, v);
    }

    public static OnSwipe.Mode valueOf(String s) {
        return (OnSwipe.Mode)Enum.valueOf(OnSwipe.Mode.class, s);
    }

    public static OnSwipe.Mode[] values() {
        return (OnSwipe.Mode[])OnSwipe.Mode.$VALUES.clone();
    }
}

