package kotlin.reflect.jvm.internal.impl.resolve;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ExternalOverridabilityCondition.Result extends Enum {
    private static final ExternalOverridabilityCondition.Result[] $VALUES;
    public static final enum ExternalOverridabilityCondition.Result CONFLICT;
    public static final enum ExternalOverridabilityCondition.Result INCOMPATIBLE;
    public static final enum ExternalOverridabilityCondition.Result OVERRIDABLE;
    public static final enum ExternalOverridabilityCondition.Result UNKNOWN;

    static {
        ExternalOverridabilityCondition.Result.OVERRIDABLE = new ExternalOverridabilityCondition.Result("OVERRIDABLE", 0);
        ExternalOverridabilityCondition.Result.CONFLICT = new ExternalOverridabilityCondition.Result("CONFLICT", 1);
        ExternalOverridabilityCondition.Result.INCOMPATIBLE = new ExternalOverridabilityCondition.Result("INCOMPATIBLE", 2);
        ExternalOverridabilityCondition.Result.UNKNOWN = new ExternalOverridabilityCondition.Result("UNKNOWN", 3);
        ExternalOverridabilityCondition.Result.$VALUES = new ExternalOverridabilityCondition.Result[]{ExternalOverridabilityCondition.Result.OVERRIDABLE, ExternalOverridabilityCondition.Result.CONFLICT, ExternalOverridabilityCondition.Result.INCOMPATIBLE, ExternalOverridabilityCondition.Result.UNKNOWN};
    }

    private ExternalOverridabilityCondition.Result(String s, int v) {
        super(s, v);
    }

    public static ExternalOverridabilityCondition.Result valueOf(String s) {
        return (ExternalOverridabilityCondition.Result)Enum.valueOf(ExternalOverridabilityCondition.Result.class, s);
    }

    public static ExternalOverridabilityCondition.Result[] values() {
        return (ExternalOverridabilityCondition.Result[])ExternalOverridabilityCondition.Result.$VALUES.clone();
    }
}

