package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class MutabilityQualifier extends Enum {
    private static final MutabilityQualifier[] $VALUES;
    public static final enum MutabilityQualifier MUTABLE;
    public static final enum MutabilityQualifier READ_ONLY;

    private static final MutabilityQualifier[] $values() [...] // Inlined contents

    static {
        MutabilityQualifier.READ_ONLY = new MutabilityQualifier("READ_ONLY", 0);
        MutabilityQualifier.MUTABLE = new MutabilityQualifier("MUTABLE", 1);
        MutabilityQualifier.$VALUES = new MutabilityQualifier[]{MutabilityQualifier.READ_ONLY, MutabilityQualifier.MUTABLE};
    }

    private MutabilityQualifier(String s, int v) {
        super(s, v);
    }

    public static MutabilityQualifier valueOf(String s) {
        return (MutabilityQualifier)Enum.valueOf(MutabilityQualifier.class, s);
    }

    public static MutabilityQualifier[] values() {
        return (MutabilityQualifier[])MutabilityQualifier.$VALUES.clone();
    }
}

