package kotlin.reflect.jvm.internal.impl.types;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class TypeCheckerState.LowerCapturedTypePolicy extends Enum {
    private static final TypeCheckerState.LowerCapturedTypePolicy[] $VALUES;
    public static final enum TypeCheckerState.LowerCapturedTypePolicy CHECK_ONLY_LOWER;
    public static final enum TypeCheckerState.LowerCapturedTypePolicy CHECK_SUBTYPE_AND_LOWER;
    public static final enum TypeCheckerState.LowerCapturedTypePolicy SKIP_LOWER;

    private static final TypeCheckerState.LowerCapturedTypePolicy[] $values() [...] // Inlined contents

    static {
        TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER = new TypeCheckerState.LowerCapturedTypePolicy("CHECK_ONLY_LOWER", 0);
        TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER = new TypeCheckerState.LowerCapturedTypePolicy("CHECK_SUBTYPE_AND_LOWER", 1);
        TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER = new TypeCheckerState.LowerCapturedTypePolicy("SKIP_LOWER", 2);
        TypeCheckerState.LowerCapturedTypePolicy.$VALUES = new TypeCheckerState.LowerCapturedTypePolicy[]{TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER, TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER, TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER};
    }

    private TypeCheckerState.LowerCapturedTypePolicy(String s, int v) {
        super(s, v);
    }

    public static TypeCheckerState.LowerCapturedTypePolicy valueOf(String s) {
        return (TypeCheckerState.LowerCapturedTypePolicy)Enum.valueOf(TypeCheckerState.LowerCapturedTypePolicy.class, s);
    }

    public static TypeCheckerState.LowerCapturedTypePolicy[] values() {
        return (TypeCheckerState.LowerCapturedTypePolicy[])TypeCheckerState.LowerCapturedTypePolicy.$VALUES.clone();
    }
}

