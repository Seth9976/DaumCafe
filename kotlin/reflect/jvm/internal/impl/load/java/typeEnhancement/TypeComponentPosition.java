package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TypeComponentPosition extends Enum {
    private static final TypeComponentPosition[] $VALUES;
    public static final enum TypeComponentPosition FLEXIBLE_LOWER;
    public static final enum TypeComponentPosition FLEXIBLE_UPPER;
    public static final enum TypeComponentPosition INFLEXIBLE;

    private static final TypeComponentPosition[] $values() [...] // Inlined contents

    static {
        TypeComponentPosition.FLEXIBLE_LOWER = new TypeComponentPosition("FLEXIBLE_LOWER", 0);
        TypeComponentPosition.FLEXIBLE_UPPER = new TypeComponentPosition("FLEXIBLE_UPPER", 1);
        TypeComponentPosition.INFLEXIBLE = new TypeComponentPosition("INFLEXIBLE", 2);
        TypeComponentPosition.$VALUES = new TypeComponentPosition[]{TypeComponentPosition.FLEXIBLE_LOWER, TypeComponentPosition.FLEXIBLE_UPPER, TypeComponentPosition.INFLEXIBLE};
    }

    private TypeComponentPosition(String s, int v) {
        super(s, v);
    }

    public static TypeComponentPosition valueOf(String s) {
        return (TypeComponentPosition)Enum.valueOf(TypeComponentPosition.class, s);
    }

    public static TypeComponentPosition[] values() {
        return (TypeComponentPosition[])TypeComponentPosition.$VALUES.clone();
    }
}

