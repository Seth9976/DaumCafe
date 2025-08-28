package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AnnotatedCallableKind extends Enum {
    private static final AnnotatedCallableKind[] $VALUES;
    public static final enum AnnotatedCallableKind FUNCTION;
    public static final enum AnnotatedCallableKind PROPERTY;
    public static final enum AnnotatedCallableKind PROPERTY_GETTER;
    public static final enum AnnotatedCallableKind PROPERTY_SETTER;

    static {
        AnnotatedCallableKind.FUNCTION = new AnnotatedCallableKind("FUNCTION", 0);
        AnnotatedCallableKind.PROPERTY = new AnnotatedCallableKind("PROPERTY", 1);
        AnnotatedCallableKind.PROPERTY_GETTER = new AnnotatedCallableKind("PROPERTY_GETTER", 2);
        AnnotatedCallableKind.PROPERTY_SETTER = new AnnotatedCallableKind("PROPERTY_SETTER", 3);
        AnnotatedCallableKind.$VALUES = new AnnotatedCallableKind[]{AnnotatedCallableKind.FUNCTION, AnnotatedCallableKind.PROPERTY, AnnotatedCallableKind.PROPERTY_GETTER, AnnotatedCallableKind.PROPERTY_SETTER};
    }

    private AnnotatedCallableKind(String s, int v) {
        super(s, v);
    }

    public static AnnotatedCallableKind valueOf(String s) {
        return (AnnotatedCallableKind)Enum.valueOf(AnnotatedCallableKind.class, s);
    }

    public static AnnotatedCallableKind[] values() {
        return (AnnotatedCallableKind[])AnnotatedCallableKind.$VALUES.clone();
    }
}

