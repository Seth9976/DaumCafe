package androidx.constraintlayout.core.dsl;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Constraint.ChainMode extends Enum {
    private static final Constraint.ChainMode[] $VALUES;
    public static final enum Constraint.ChainMode PACKED;
    public static final enum Constraint.ChainMode SPREAD;
    public static final enum Constraint.ChainMode SPREAD_INSIDE;

    private static Constraint.ChainMode[] $values() [...] // Inlined contents

    static {
        Constraint.ChainMode.SPREAD = new Constraint.ChainMode("SPREAD", 0);
        Constraint.ChainMode.SPREAD_INSIDE = new Constraint.ChainMode("SPREAD_INSIDE", 1);
        Constraint.ChainMode.PACKED = new Constraint.ChainMode("PACKED", 2);
        Constraint.ChainMode.$VALUES = new Constraint.ChainMode[]{Constraint.ChainMode.SPREAD, Constraint.ChainMode.SPREAD_INSIDE, Constraint.ChainMode.PACKED};
    }

    private Constraint.ChainMode(String s, int v) {
        super(s, v);
    }

    public static Constraint.ChainMode valueOf(String s) {
        return (Constraint.ChainMode)Enum.valueOf(Constraint.ChainMode.class, s);
    }

    public static Constraint.ChainMode[] values() {
        return (Constraint.ChainMode[])Constraint.ChainMode.$VALUES.clone();
    }
}

