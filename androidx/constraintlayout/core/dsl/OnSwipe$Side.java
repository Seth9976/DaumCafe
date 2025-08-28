package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OnSwipe.Side extends Enum {
    private static final OnSwipe.Side[] $VALUES;
    public static final enum OnSwipe.Side BOTTOM;
    public static final enum OnSwipe.Side END;
    public static final enum OnSwipe.Side LEFT;
    public static final enum OnSwipe.Side MIDDLE;
    public static final enum OnSwipe.Side RIGHT;
    public static final enum OnSwipe.Side START;
    public static final enum OnSwipe.Side TOP;

    private static OnSwipe.Side[] $values() [...] // Inlined contents

    static {
        OnSwipe.Side.TOP = new OnSwipe.Side("TOP", 0);
        OnSwipe.Side.LEFT = new OnSwipe.Side("LEFT", 1);
        OnSwipe.Side.RIGHT = new OnSwipe.Side("RIGHT", 2);
        OnSwipe.Side.BOTTOM = new OnSwipe.Side("BOTTOM", 3);
        OnSwipe.Side.MIDDLE = new OnSwipe.Side("MIDDLE", 4);
        OnSwipe.Side.START = new OnSwipe.Side("START", 5);
        OnSwipe.Side.END = new OnSwipe.Side("END", 6);
        OnSwipe.Side.$VALUES = new OnSwipe.Side[]{OnSwipe.Side.TOP, OnSwipe.Side.LEFT, OnSwipe.Side.RIGHT, OnSwipe.Side.BOTTOM, OnSwipe.Side.MIDDLE, OnSwipe.Side.START, OnSwipe.Side.END};
    }

    private OnSwipe.Side(String s, int v) {
        super(s, v);
    }

    public static OnSwipe.Side valueOf(String s) {
        return (OnSwipe.Side)Enum.valueOf(OnSwipe.Side.class, s);
    }

    public static OnSwipe.Side[] values() {
        return (OnSwipe.Side[])OnSwipe.Side.$VALUES.clone();
    }
}

