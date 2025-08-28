package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DeprecationLevelValue extends Enum {
    private static final DeprecationLevelValue[] $VALUES;
    public static final enum DeprecationLevelValue ERROR;
    public static final enum DeprecationLevelValue HIDDEN;
    public static final enum DeprecationLevelValue WARNING;

    private static final DeprecationLevelValue[] $values() [...] // Inlined contents

    static {
        DeprecationLevelValue.WARNING = new DeprecationLevelValue("WARNING", 0);
        DeprecationLevelValue.ERROR = new DeprecationLevelValue("ERROR", 1);
        DeprecationLevelValue.HIDDEN = new DeprecationLevelValue("HIDDEN", 2);
        DeprecationLevelValue.$VALUES = new DeprecationLevelValue[]{DeprecationLevelValue.WARNING, DeprecationLevelValue.ERROR, DeprecationLevelValue.HIDDEN};
    }

    private DeprecationLevelValue(String s, int v) {
        super(s, v);
    }

    public static DeprecationLevelValue valueOf(String s) {
        return (DeprecationLevelValue)Enum.valueOf(DeprecationLevelValue.class, s);
    }

    public static DeprecationLevelValue[] values() {
        return (DeprecationLevelValue[])DeprecationLevelValue.$VALUES.clone();
    }
}

