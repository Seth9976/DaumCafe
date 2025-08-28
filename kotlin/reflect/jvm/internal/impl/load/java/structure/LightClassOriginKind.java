package kotlin.reflect.jvm.internal.impl.load.java.structure;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class LightClassOriginKind extends Enum {
    private static final LightClassOriginKind[] $VALUES;
    public static final enum LightClassOriginKind BINARY;
    public static final enum LightClassOriginKind SOURCE;

    private static final LightClassOriginKind[] $values() [...] // Inlined contents

    static {
        LightClassOriginKind.SOURCE = new LightClassOriginKind("SOURCE", 0);
        LightClassOriginKind.BINARY = new LightClassOriginKind("BINARY", 1);
        LightClassOriginKind.$VALUES = new LightClassOriginKind[]{LightClassOriginKind.SOURCE, LightClassOriginKind.BINARY};
    }

    private LightClassOriginKind(String s, int v) {
        super(s, v);
    }

    public static LightClassOriginKind valueOf(String s) {
        return (LightClassOriginKind)Enum.valueOf(LightClassOriginKind.class, s);
    }

    public static LightClassOriginKind[] values() {
        return (LightClassOriginKind[])LightClassOriginKind.$VALUES.clone();
    }
}

