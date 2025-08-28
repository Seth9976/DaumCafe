package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class NullabilityQualifier extends Enum {
    private static final NullabilityQualifier[] $VALUES;
    public static final enum NullabilityQualifier FORCE_FLEXIBILITY;
    public static final enum NullabilityQualifier NOT_NULL;
    public static final enum NullabilityQualifier NULLABLE;

    private static final NullabilityQualifier[] $values() [...] // Inlined contents

    static {
        NullabilityQualifier.FORCE_FLEXIBILITY = new NullabilityQualifier("FORCE_FLEXIBILITY", 0);
        NullabilityQualifier.NULLABLE = new NullabilityQualifier("NULLABLE", 1);
        NullabilityQualifier.NOT_NULL = new NullabilityQualifier("NOT_NULL", 2);
        NullabilityQualifier.$VALUES = new NullabilityQualifier[]{NullabilityQualifier.FORCE_FLEXIBILITY, NullabilityQualifier.NULLABLE, NullabilityQualifier.NOT_NULL};
    }

    private NullabilityQualifier(String s, int v) {
        super(s, v);
    }

    public static NullabilityQualifier valueOf(String s) {
        return (NullabilityQualifier)Enum.valueOf(NullabilityQualifier.class, s);
    }

    public static NullabilityQualifier[] values() {
        return (NullabilityQualifier[])NullabilityQualifier.$VALUES.clone();
    }
}

