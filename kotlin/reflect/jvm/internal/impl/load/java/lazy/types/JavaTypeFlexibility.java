package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class JavaTypeFlexibility extends Enum {
    private static final JavaTypeFlexibility[] $VALUES;
    public static final enum JavaTypeFlexibility FLEXIBLE_LOWER_BOUND;
    public static final enum JavaTypeFlexibility FLEXIBLE_UPPER_BOUND;
    public static final enum JavaTypeFlexibility INFLEXIBLE;

    private static final JavaTypeFlexibility[] $values() [...] // Inlined contents

    static {
        JavaTypeFlexibility.INFLEXIBLE = new JavaTypeFlexibility("INFLEXIBLE", 0);
        JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND = new JavaTypeFlexibility("FLEXIBLE_UPPER_BOUND", 1);
        JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND = new JavaTypeFlexibility("FLEXIBLE_LOWER_BOUND", 2);
        JavaTypeFlexibility.$VALUES = new JavaTypeFlexibility[]{JavaTypeFlexibility.INFLEXIBLE, JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND, JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND};
    }

    private JavaTypeFlexibility(String s, int v) {
        super(s, v);
    }

    public static JavaTypeFlexibility valueOf(String s) {
        return (JavaTypeFlexibility)Enum.valueOf(JavaTypeFlexibility.class, s);
    }

    public static JavaTypeFlexibility[] values() {
        return (JavaTypeFlexibility[])JavaTypeFlexibility.$VALUES.clone();
    }
}

