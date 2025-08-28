package kotlin.reflect.jvm.internal.impl.resolve;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OverridingUtil.OverrideCompatibilityInfo.Result extends Enum {
    private static final OverridingUtil.OverrideCompatibilityInfo.Result[] $VALUES;
    public static final enum OverridingUtil.OverrideCompatibilityInfo.Result CONFLICT;
    public static final enum OverridingUtil.OverrideCompatibilityInfo.Result INCOMPATIBLE;
    public static final enum OverridingUtil.OverrideCompatibilityInfo.Result OVERRIDABLE;

    static {
        OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE = new OverridingUtil.OverrideCompatibilityInfo.Result("OVERRIDABLE", 0);
        OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE = new OverridingUtil.OverrideCompatibilityInfo.Result("INCOMPATIBLE", 1);
        OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT = new OverridingUtil.OverrideCompatibilityInfo.Result("CONFLICT", 2);
        OverridingUtil.OverrideCompatibilityInfo.Result.$VALUES = new OverridingUtil.OverrideCompatibilityInfo.Result[]{OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE, OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE, OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT};
    }

    private OverridingUtil.OverrideCompatibilityInfo.Result(String s, int v) {
        super(s, v);
    }

    public static OverridingUtil.OverrideCompatibilityInfo.Result valueOf(String s) {
        return (OverridingUtil.OverrideCompatibilityInfo.Result)Enum.valueOf(OverridingUtil.OverrideCompatibilityInfo.Result.class, s);
    }

    public static OverridingUtil.OverrideCompatibilityInfo.Result[] values() {
        return (OverridingUtil.OverrideCompatibilityInfo.Result[])OverridingUtil.OverrideCompatibilityInfo.Result.$VALUES.clone();
    }
}

