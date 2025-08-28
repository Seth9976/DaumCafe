package kotlin.reflect.jvm.internal.impl.types;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TypeUsage extends Enum {
    private static final TypeUsage[] $VALUES;
    public static final enum TypeUsage COMMON;
    public static final enum TypeUsage SUPERTYPE;

    private static final TypeUsage[] $values() [...] // Inlined contents

    static {
        TypeUsage.SUPERTYPE = new TypeUsage("SUPERTYPE", 0);
        TypeUsage.COMMON = new TypeUsage("COMMON", 1);
        TypeUsage.$VALUES = new TypeUsage[]{TypeUsage.SUPERTYPE, TypeUsage.COMMON};
    }

    private TypeUsage(String s, int v) {
        super(s, v);
    }

    public static TypeUsage valueOf(String s) {
        return (TypeUsage)Enum.valueOf(TypeUsage.class, s);
    }

    public static TypeUsage[] values() {
        return (TypeUsage[])TypeUsage.$VALUES.clone();
    }
}

