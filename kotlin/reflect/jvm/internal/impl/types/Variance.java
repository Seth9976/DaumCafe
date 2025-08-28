package kotlin.reflect.jvm.internal.impl.types;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Variance extends Enum {
    private static final Variance[] $VALUES;
    public static final enum Variance INVARIANT;
    public static final enum Variance IN_VARIANCE;
    public static final enum Variance OUT_VARIANCE;
    private final boolean allowsInPosition;
    private final boolean allowsOutPosition;
    private final String label;
    private final int superpositionFactor;

    private static final Variance[] $values() [...] // Inlined contents

    static {
        Variance.INVARIANT = new Variance("INVARIANT", 0, "", true, true, 0);
        Variance.IN_VARIANCE = new Variance("IN_VARIANCE", 1, "in", true, false, -1);
        Variance.OUT_VARIANCE = new Variance("OUT_VARIANCE", 2, "out", false, true, 1);
        Variance.$VALUES = new Variance[]{Variance.INVARIANT, Variance.IN_VARIANCE, Variance.OUT_VARIANCE};
    }

    private Variance(String s, int v, String s1, boolean z, boolean z1, int v1) {
        super(s, v);
        this.label = s1;
        this.allowsInPosition = z;
        this.allowsOutPosition = z1;
        this.superpositionFactor = v1;
    }

    public final boolean getAllowsOutPosition() {
        return this.allowsOutPosition;
    }

    public final String getLabel() {
        return this.label;
    }

    @Override
    public String toString() {
        return this.label;
    }

    public static Variance valueOf(String s) {
        return (Variance)Enum.valueOf(Variance.class, s);
    }

    public static Variance[] values() {
        return (Variance[])Variance.$VALUES.clone();
    }
}

