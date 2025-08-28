package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Constraint.Behaviour extends Enum {
    private static final Constraint.Behaviour[] $VALUES;
    public static final enum Constraint.Behaviour PERCENT;
    public static final enum Constraint.Behaviour RATIO;
    public static final enum Constraint.Behaviour RESOLVED;
    public static final enum Constraint.Behaviour SPREAD;
    public static final enum Constraint.Behaviour WRAP;

    private static Constraint.Behaviour[] $values() [...] // Inlined contents

    static {
        Constraint.Behaviour.SPREAD = new Constraint.Behaviour("SPREAD", 0);
        Constraint.Behaviour.WRAP = new Constraint.Behaviour("WRAP", 1);
        Constraint.Behaviour.PERCENT = new Constraint.Behaviour("PERCENT", 2);
        Constraint.Behaviour.RATIO = new Constraint.Behaviour("RATIO", 3);
        Constraint.Behaviour.RESOLVED = new Constraint.Behaviour("RESOLVED", 4);
        Constraint.Behaviour.$VALUES = new Constraint.Behaviour[]{Constraint.Behaviour.SPREAD, Constraint.Behaviour.WRAP, Constraint.Behaviour.PERCENT, Constraint.Behaviour.RATIO, Constraint.Behaviour.RESOLVED};
    }

    private Constraint.Behaviour(String s, int v) {
        super(s, v);
    }

    public static Constraint.Behaviour valueOf(String s) {
        return (Constraint.Behaviour)Enum.valueOf(Constraint.Behaviour.class, s);
    }

    public static Constraint.Behaviour[] values() {
        return (Constraint.Behaviour[])Constraint.Behaviour.$VALUES.clone();
    }
}

