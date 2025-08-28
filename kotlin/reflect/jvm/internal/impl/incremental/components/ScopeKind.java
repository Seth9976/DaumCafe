package kotlin.reflect.jvm.internal.impl.incremental.components;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ScopeKind extends Enum {
    private static final ScopeKind[] $VALUES;
    public static final enum ScopeKind CLASSIFIER;
    public static final enum ScopeKind PACKAGE;

    private static final ScopeKind[] $values() [...] // Inlined contents

    static {
        ScopeKind.PACKAGE = new ScopeKind("PACKAGE", 0);
        ScopeKind.CLASSIFIER = new ScopeKind("CLASSIFIER", 1);
        ScopeKind.$VALUES = new ScopeKind[]{ScopeKind.PACKAGE, ScopeKind.CLASSIFIER};
    }

    private ScopeKind(String s, int v) {
        super(s, v);
    }

    public static ScopeKind valueOf(String s) {
        return (ScopeKind)Enum.valueOf(ScopeKind.class, s);
    }

    public static ScopeKind[] values() {
        return (ScopeKind[])ScopeKind.$VALUES.clone();
    }
}

