package kotlin.reflect.jvm.internal.impl.resolve;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ExternalOverridabilityCondition.Contract extends Enum {
    private static final ExternalOverridabilityCondition.Contract[] $VALUES;
    public static final enum ExternalOverridabilityCondition.Contract BOTH;
    public static final enum ExternalOverridabilityCondition.Contract CONFLICTS_ONLY;
    public static final enum ExternalOverridabilityCondition.Contract SUCCESS_ONLY;

    static {
        ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY = new ExternalOverridabilityCondition.Contract("CONFLICTS_ONLY", 0);
        ExternalOverridabilityCondition.Contract.SUCCESS_ONLY = new ExternalOverridabilityCondition.Contract("SUCCESS_ONLY", 1);
        ExternalOverridabilityCondition.Contract.BOTH = new ExternalOverridabilityCondition.Contract("BOTH", 2);
        ExternalOverridabilityCondition.Contract.$VALUES = new ExternalOverridabilityCondition.Contract[]{ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY, ExternalOverridabilityCondition.Contract.SUCCESS_ONLY, ExternalOverridabilityCondition.Contract.BOTH};
    }

    private ExternalOverridabilityCondition.Contract(String s, int v) {
        super(s, v);
    }

    public static ExternalOverridabilityCondition.Contract valueOf(String s) {
        return (ExternalOverridabilityCondition.Contract)Enum.valueOf(ExternalOverridabilityCondition.Contract.class, s);
    }

    public static ExternalOverridabilityCondition.Contract[] values() {
        return (ExternalOverridabilityCondition.Contract[])ExternalOverridabilityCondition.Contract.$VALUES.clone();
    }
}

