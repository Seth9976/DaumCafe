package kotlin.reflect.jvm.internal.impl.descriptors;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ClassKind extends Enum {
    private static final ClassKind[] $VALUES;
    public static final enum ClassKind ANNOTATION_CLASS;
    public static final enum ClassKind CLASS;
    public static final enum ClassKind ENUM_CLASS;
    public static final enum ClassKind ENUM_ENTRY;
    public static final enum ClassKind INTERFACE;
    public static final enum ClassKind OBJECT;
    private final String codeRepresentation;

    private static final ClassKind[] $values() [...] // Inlined contents

    static {
        ClassKind.CLASS = new ClassKind("CLASS", 0, "class");
        ClassKind.INTERFACE = new ClassKind("INTERFACE", 1, "interface");
        ClassKind.ENUM_CLASS = new ClassKind("ENUM_CLASS", 2, "enum class");
        ClassKind.ENUM_ENTRY = new ClassKind("ENUM_ENTRY", 3, null);
        ClassKind.ANNOTATION_CLASS = new ClassKind("ANNOTATION_CLASS", 4, "annotation class");
        ClassKind.OBJECT = new ClassKind("OBJECT", 5, "object");
        ClassKind.$VALUES = new ClassKind[]{ClassKind.CLASS, ClassKind.INTERFACE, ClassKind.ENUM_CLASS, ClassKind.ENUM_ENTRY, ClassKind.ANNOTATION_CLASS, ClassKind.OBJECT};
    }

    private ClassKind(String s, int v, String s1) {
        super(s, v);
        this.codeRepresentation = s1;
    }

    public final boolean isSingleton() {
        return this == ClassKind.OBJECT || this == ClassKind.ENUM_ENTRY;
    }

    public static ClassKind valueOf(String s) {
        return (ClassKind)Enum.valueOf(ClassKind.class, s);
    }

    public static ClassKind[] values() {
        return (ClassKind[])ClassKind.$VALUES.clone();
    }
}

