package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Constraint.HSide extends Enum {
    private static final Constraint.HSide[] $VALUES;
    public static final enum Constraint.HSide END;
    public static final enum Constraint.HSide LEFT;
    public static final enum Constraint.HSide RIGHT;
    public static final enum Constraint.HSide START;

    private static Constraint.HSide[] $values() [...] // Inlined contents

    static {
        Constraint.HSide.LEFT = new Constraint.HSide("LEFT", 0);
        Constraint.HSide.RIGHT = new Constraint.HSide("RIGHT", 1);
        Constraint.HSide.START = new Constraint.HSide("START", 2);
        Constraint.HSide.END = new Constraint.HSide("END", 3);
        Constraint.HSide.$VALUES = new Constraint.HSide[]{Constraint.HSide.LEFT, Constraint.HSide.RIGHT, Constraint.HSide.START, Constraint.HSide.END};
    }

    private Constraint.HSide(String s, int v) {
        super(s, v);
    }

    public static Constraint.HSide valueOf(String s) {
        return (Constraint.HSide)Enum.valueOf(Constraint.HSide.class, s);
    }

    public static Constraint.HSide[] values() {
        return (Constraint.HSide[])Constraint.HSide.$VALUES.clone();
    }
}

