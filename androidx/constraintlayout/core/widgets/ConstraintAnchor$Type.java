package androidx.constraintlayout.core.widgets;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ConstraintAnchor.Type extends Enum {
    private static final ConstraintAnchor.Type[] $VALUES;
    public static final enum ConstraintAnchor.Type BASELINE;
    public static final enum ConstraintAnchor.Type BOTTOM;
    public static final enum ConstraintAnchor.Type CENTER;
    public static final enum ConstraintAnchor.Type CENTER_X;
    public static final enum ConstraintAnchor.Type CENTER_Y;
    public static final enum ConstraintAnchor.Type LEFT;
    public static final enum ConstraintAnchor.Type NONE;
    public static final enum ConstraintAnchor.Type RIGHT;
    public static final enum ConstraintAnchor.Type TOP;

    private static ConstraintAnchor.Type[] $values() [...] // Inlined contents

    static {
        ConstraintAnchor.Type.NONE = new ConstraintAnchor.Type("NONE", 0);
        ConstraintAnchor.Type.LEFT = new ConstraintAnchor.Type("LEFT", 1);
        ConstraintAnchor.Type.TOP = new ConstraintAnchor.Type("TOP", 2);
        ConstraintAnchor.Type.RIGHT = new ConstraintAnchor.Type("RIGHT", 3);
        ConstraintAnchor.Type.BOTTOM = new ConstraintAnchor.Type("BOTTOM", 4);
        ConstraintAnchor.Type.BASELINE = new ConstraintAnchor.Type("BASELINE", 5);
        ConstraintAnchor.Type.CENTER = new ConstraintAnchor.Type("CENTER", 6);
        ConstraintAnchor.Type.CENTER_X = new ConstraintAnchor.Type("CENTER_X", 7);
        ConstraintAnchor.Type.CENTER_Y = new ConstraintAnchor.Type("CENTER_Y", 8);
        ConstraintAnchor.Type.$VALUES = new ConstraintAnchor.Type[]{ConstraintAnchor.Type.NONE, ConstraintAnchor.Type.LEFT, ConstraintAnchor.Type.TOP, ConstraintAnchor.Type.RIGHT, ConstraintAnchor.Type.BOTTOM, ConstraintAnchor.Type.BASELINE, ConstraintAnchor.Type.CENTER, ConstraintAnchor.Type.CENTER_X, ConstraintAnchor.Type.CENTER_Y};
    }

    private ConstraintAnchor.Type(String s, int v) {
        super(s, v);
    }

    public static ConstraintAnchor.Type valueOf(String s) {
        return (ConstraintAnchor.Type)Enum.valueOf(ConstraintAnchor.Type.class, s);
    }

    public static ConstraintAnchor.Type[] values() {
        return (ConstraintAnchor.Type[])ConstraintAnchor.Type.$VALUES.clone();
    }
}

