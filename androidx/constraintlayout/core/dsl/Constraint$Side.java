package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Constraint.Side extends Enum {
    private static final Constraint.Side[] $VALUES;
    public static final enum Constraint.Side BASELINE;
    public static final enum Constraint.Side BOTTOM;
    public static final enum Constraint.Side END;
    public static final enum Constraint.Side LEFT;
    public static final enum Constraint.Side RIGHT;
    public static final enum Constraint.Side START;
    public static final enum Constraint.Side TOP;

    private static Constraint.Side[] $values() [...] // Inlined contents

    static {
        Constraint.Side.LEFT = new Constraint.Side("LEFT", 0);
        Constraint.Side.RIGHT = new Constraint.Side("RIGHT", 1);
        Constraint.Side.TOP = new Constraint.Side("TOP", 2);
        Constraint.Side.BOTTOM = new Constraint.Side("BOTTOM", 3);
        Constraint.Side.START = new Constraint.Side("START", 4);
        Constraint.Side.END = new Constraint.Side("END", 5);
        Constraint.Side.BASELINE = new Constraint.Side("BASELINE", 6);
        Constraint.Side.$VALUES = new Constraint.Side[]{Constraint.Side.LEFT, Constraint.Side.RIGHT, Constraint.Side.TOP, Constraint.Side.BOTTOM, Constraint.Side.START, Constraint.Side.END, Constraint.Side.BASELINE};
    }

    private Constraint.Side(String s, int v) {
        super(s, v);
    }

    public static Constraint.Side valueOf(String s) {
        return (Constraint.Side)Enum.valueOf(Constraint.Side.class, s);
    }

    public static Constraint.Side[] values() {
        return (Constraint.Side[])Constraint.Side.$VALUES.clone();
    }
}

