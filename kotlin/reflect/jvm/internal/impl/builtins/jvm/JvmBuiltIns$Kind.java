package kotlin.reflect.jvm.internal.impl.builtins.jvm;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class JvmBuiltIns.Kind extends Enum {
    private static final JvmBuiltIns.Kind[] $VALUES;
    public static final enum JvmBuiltIns.Kind FALLBACK;
    public static final enum JvmBuiltIns.Kind FROM_CLASS_LOADER;
    public static final enum JvmBuiltIns.Kind FROM_DEPENDENCIES;

    private static final JvmBuiltIns.Kind[] $values() [...] // Inlined contents

    static {
        JvmBuiltIns.Kind.FROM_DEPENDENCIES = new JvmBuiltIns.Kind("FROM_DEPENDENCIES", 0);
        JvmBuiltIns.Kind.FROM_CLASS_LOADER = new JvmBuiltIns.Kind("FROM_CLASS_LOADER", 1);
        JvmBuiltIns.Kind.FALLBACK = new JvmBuiltIns.Kind("FALLBACK", 2);
        JvmBuiltIns.Kind.$VALUES = new JvmBuiltIns.Kind[]{JvmBuiltIns.Kind.FROM_DEPENDENCIES, JvmBuiltIns.Kind.FROM_CLASS_LOADER, JvmBuiltIns.Kind.FALLBACK};
    }

    private JvmBuiltIns.Kind(String s, int v) {
        super(s, v);
    }

    public static JvmBuiltIns.Kind valueOf(String s) {
        return (JvmBuiltIns.Kind)Enum.valueOf(JvmBuiltIns.Kind.class, s);
    }

    public static JvmBuiltIns.Kind[] values() {
        return (JvmBuiltIns.Kind[])JvmBuiltIns.Kind.$VALUES.clone();
    }
}

