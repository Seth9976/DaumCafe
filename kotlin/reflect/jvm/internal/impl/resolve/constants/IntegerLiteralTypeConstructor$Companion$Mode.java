package kotlin.reflect.jvm.internal.impl.resolve.constants;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class IntegerLiteralTypeConstructor.Companion.Mode extends Enum {
    private static final IntegerLiteralTypeConstructor.Companion.Mode[] $VALUES;
    public static final enum IntegerLiteralTypeConstructor.Companion.Mode COMMON_SUPER_TYPE;
    public static final enum IntegerLiteralTypeConstructor.Companion.Mode INTERSECTION_TYPE;

    private static final IntegerLiteralTypeConstructor.Companion.Mode[] $values() [...] // Inlined contents

    static {
        IntegerLiteralTypeConstructor.Companion.Mode.COMMON_SUPER_TYPE = new IntegerLiteralTypeConstructor.Companion.Mode("COMMON_SUPER_TYPE", 0);
        IntegerLiteralTypeConstructor.Companion.Mode.INTERSECTION_TYPE = new IntegerLiteralTypeConstructor.Companion.Mode("INTERSECTION_TYPE", 1);
        IntegerLiteralTypeConstructor.Companion.Mode.$VALUES = new IntegerLiteralTypeConstructor.Companion.Mode[]{IntegerLiteralTypeConstructor.Companion.Mode.COMMON_SUPER_TYPE, IntegerLiteralTypeConstructor.Companion.Mode.INTERSECTION_TYPE};
    }

    private IntegerLiteralTypeConstructor.Companion.Mode(String s, int v) {
        super(s, v);
    }

    public static IntegerLiteralTypeConstructor.Companion.Mode valueOf(String s) {
        return (IntegerLiteralTypeConstructor.Companion.Mode)Enum.valueOf(IntegerLiteralTypeConstructor.Companion.Mode.class, s);
    }

    public static IntegerLiteralTypeConstructor.Companion.Mode[] values() {
        return (IntegerLiteralTypeConstructor.Companion.Mode[])IntegerLiteralTypeConstructor.Companion.Mode.$VALUES.clone();
    }
}

