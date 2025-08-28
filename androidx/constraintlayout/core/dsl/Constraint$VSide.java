package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Constraint.VSide extends Enum {
    private static final Constraint.VSide[] $VALUES;
    public static final enum Constraint.VSide BASELINE;
    public static final enum Constraint.VSide BOTTOM;
    public static final enum Constraint.VSide TOP;

    private static Constraint.VSide[] $values() [...] // Inlined contents

    static {
        Constraint.VSide.TOP = new Constraint.VSide("TOP", 0);
        Constraint.VSide.BOTTOM = new Constraint.VSide("BOTTOM", 1);
        Constraint.VSide.BASELINE = new Constraint.VSide("BASELINE", 2);
        Constraint.VSide.$VALUES = new Constraint.VSide[]{Constraint.VSide.TOP, Constraint.VSide.BOTTOM, Constraint.VSide.BASELINE};
    }

    private Constraint.VSide(String s, int v) {
        super(s, v);
    }

    public static Constraint.VSide valueOf(String s) {
        return (Constraint.VSide)Enum.valueOf(Constraint.VSide.class, s);
    }

    public static Constraint.VSide[] values() {
        return (Constraint.VSide[])Constraint.VSide.$VALUES.clone();
    }
}

