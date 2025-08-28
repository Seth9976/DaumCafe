package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OnSwipe.Drag extends Enum {
    private static final OnSwipe.Drag[] $VALUES;
    public static final enum OnSwipe.Drag ANTICLOCKWISE;
    public static final enum OnSwipe.Drag CLOCKWISE;
    public static final enum OnSwipe.Drag DOWN;
    public static final enum OnSwipe.Drag END;
    public static final enum OnSwipe.Drag LEFT;
    public static final enum OnSwipe.Drag RIGHT;
    public static final enum OnSwipe.Drag START;
    public static final enum OnSwipe.Drag UP;

    private static OnSwipe.Drag[] $values() [...] // Inlined contents

    static {
        OnSwipe.Drag.UP = new OnSwipe.Drag("UP", 0);
        OnSwipe.Drag.DOWN = new OnSwipe.Drag("DOWN", 1);
        OnSwipe.Drag.LEFT = new OnSwipe.Drag("LEFT", 2);
        OnSwipe.Drag.RIGHT = new OnSwipe.Drag("RIGHT", 3);
        OnSwipe.Drag.START = new OnSwipe.Drag("START", 4);
        OnSwipe.Drag.END = new OnSwipe.Drag("END", 5);
        OnSwipe.Drag.CLOCKWISE = new OnSwipe.Drag("CLOCKWISE", 6);
        OnSwipe.Drag.ANTICLOCKWISE = new OnSwipe.Drag("ANTICLOCKWISE", 7);
        OnSwipe.Drag.$VALUES = new OnSwipe.Drag[]{OnSwipe.Drag.UP, OnSwipe.Drag.DOWN, OnSwipe.Drag.LEFT, OnSwipe.Drag.RIGHT, OnSwipe.Drag.START, OnSwipe.Drag.END, OnSwipe.Drag.CLOCKWISE, OnSwipe.Drag.ANTICLOCKWISE};
    }

    private OnSwipe.Drag(String s, int v) {
        super(s, v);
    }

    public static OnSwipe.Drag valueOf(String s) {
        return (OnSwipe.Drag)Enum.valueOf(OnSwipe.Drag.class, s);
    }

    public static OnSwipe.Drag[] values() {
        return (OnSwipe.Drag[])OnSwipe.Drag.$VALUES.clone();
    }
}

