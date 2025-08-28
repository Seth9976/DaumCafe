package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DeserializedContainerAbiStability extends Enum {
    private static final DeserializedContainerAbiStability[] $VALUES;
    public static final enum DeserializedContainerAbiStability FIR_UNSTABLE;
    public static final enum DeserializedContainerAbiStability IR_UNSTABLE;
    public static final enum DeserializedContainerAbiStability STABLE;

    private static final DeserializedContainerAbiStability[] $values() [...] // Inlined contents

    static {
        DeserializedContainerAbiStability.STABLE = new DeserializedContainerAbiStability("STABLE", 0);
        DeserializedContainerAbiStability.FIR_UNSTABLE = new DeserializedContainerAbiStability("FIR_UNSTABLE", 1);
        DeserializedContainerAbiStability.IR_UNSTABLE = new DeserializedContainerAbiStability("IR_UNSTABLE", 2);
        DeserializedContainerAbiStability.$VALUES = new DeserializedContainerAbiStability[]{DeserializedContainerAbiStability.STABLE, DeserializedContainerAbiStability.FIR_UNSTABLE, DeserializedContainerAbiStability.IR_UNSTABLE};
    }

    private DeserializedContainerAbiStability(String s, int v) {
        super(s, v);
    }

    public static DeserializedContainerAbiStability valueOf(String s) {
        return (DeserializedContainerAbiStability)Enum.valueOf(DeserializedContainerAbiStability.class, s);
    }

    public static DeserializedContainerAbiStability[] values() {
        return (DeserializedContainerAbiStability[])DeserializedContainerAbiStability.$VALUES.clone();
    }
}

