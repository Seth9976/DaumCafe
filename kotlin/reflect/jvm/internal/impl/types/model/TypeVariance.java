package kotlin.reflect.jvm.internal.impl.types.model;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TypeVariance extends Enum {
    private static final TypeVariance[] $VALUES;
    public static final enum TypeVariance IN;
    public static final enum TypeVariance INV;
    public static final enum TypeVariance OUT;
    private final String presentation;

    private static final TypeVariance[] $values() [...] // Inlined contents

    static {
        TypeVariance.IN = new TypeVariance("IN", 0, "in");
        TypeVariance.OUT = new TypeVariance("OUT", 1, "out");
        TypeVariance.INV = new TypeVariance("INV", 2, "");
        TypeVariance.$VALUES = new TypeVariance[]{TypeVariance.IN, TypeVariance.OUT, TypeVariance.INV};
    }

    private TypeVariance(String s, int v, String s1) {
        super(s, v);
        this.presentation = s1;
    }

    @Override
    public String toString() {
        return this.presentation;
    }

    public static TypeVariance valueOf(String s) {
        return (TypeVariance)Enum.valueOf(TypeVariance.class, s);
    }

    public static TypeVariance[] values() {
        return (TypeVariance[])TypeVariance.$VALUES.clone();
    }
}

