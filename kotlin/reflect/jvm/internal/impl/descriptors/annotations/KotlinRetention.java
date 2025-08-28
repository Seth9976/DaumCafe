package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class KotlinRetention extends Enum {
    private static final KotlinRetention[] $VALUES;
    public static final enum KotlinRetention BINARY;
    public static final enum KotlinRetention RUNTIME;
    public static final enum KotlinRetention SOURCE;

    private static final KotlinRetention[] $values() [...] // Inlined contents

    static {
        KotlinRetention.RUNTIME = new KotlinRetention("RUNTIME", 0);
        KotlinRetention.BINARY = new KotlinRetention("BINARY", 1);
        KotlinRetention.SOURCE = new KotlinRetention("SOURCE", 2);
        KotlinRetention.$VALUES = new KotlinRetention[]{KotlinRetention.RUNTIME, KotlinRetention.BINARY, KotlinRetention.SOURCE};
    }

    private KotlinRetention(String s, int v) {
        super(s, v);
    }

    public static KotlinRetention valueOf(String s) {
        return (KotlinRetention)Enum.valueOf(KotlinRetention.class, s);
    }

    public static KotlinRetention[] values() {
        return (KotlinRetention[])KotlinRetention.$VALUES.clone();
    }
}

