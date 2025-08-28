package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.MethodOptions.IdempotencyLevel extends Enum implements c1 {
    private static final DescriptorProtos.MethodOptions.IdempotencyLevel[] $VALUES = null;
    public static final enum DescriptorProtos.MethodOptions.IdempotencyLevel IDEMPOTENCY_UNKNOWN = null;
    public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
    public static final enum DescriptorProtos.MethodOptions.IdempotencyLevel IDEMPOTENT = null;
    public static final int IDEMPOTENT_VALUE = 2;
    public static final enum DescriptorProtos.MethodOptions.IdempotencyLevel NO_SIDE_EFFECTS = null;
    public static final int NO_SIDE_EFFECTS_VALUE = 1;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.MethodOptions.IdempotencyLevel.IDEMPOTENCY_UNKNOWN = new DescriptorProtos.MethodOptions.IdempotencyLevel("IDEMPOTENCY_UNKNOWN", 0, 0);
        DescriptorProtos.MethodOptions.IdempotencyLevel.NO_SIDE_EFFECTS = new DescriptorProtos.MethodOptions.IdempotencyLevel("NO_SIDE_EFFECTS", 1, 1);
        DescriptorProtos.MethodOptions.IdempotencyLevel.IDEMPOTENT = new DescriptorProtos.MethodOptions.IdempotencyLevel("IDEMPOTENT", 2, 2);
        DescriptorProtos.MethodOptions.IdempotencyLevel.$VALUES = new DescriptorProtos.MethodOptions.IdempotencyLevel[]{DescriptorProtos.MethodOptions.IdempotencyLevel.IDEMPOTENCY_UNKNOWN, DescriptorProtos.MethodOptions.IdempotencyLevel.NO_SIDE_EFFECTS, DescriptorProtos.MethodOptions.IdempotencyLevel.IDEMPOTENT};
        DescriptorProtos.MethodOptions.IdempotencyLevel.internalValueMap = new t0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.MethodOptions.IdempotencyLevel(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.MethodOptions.IdempotencyLevel forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.MethodOptions.IdempotencyLevel.IDEMPOTENCY_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.MethodOptions.IdempotencyLevel.NO_SIDE_EFFECTS;
            }
            case 2: {
                return DescriptorProtos.MethodOptions.IdempotencyLevel.IDEMPOTENT;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.c1
    public final int getNumber() {
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return DescriptorProtos.MethodOptions.IdempotencyLevel.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return u0.a;
    }

    @Deprecated
    public static DescriptorProtos.MethodOptions.IdempotencyLevel valueOf(int v) {
        return DescriptorProtos.MethodOptions.IdempotencyLevel.forNumber(v);
    }

    public static DescriptorProtos.MethodOptions.IdempotencyLevel valueOf(String s) {
        return (DescriptorProtos.MethodOptions.IdempotencyLevel)Enum.valueOf(DescriptorProtos.MethodOptions.IdempotencyLevel.class, s);
    }

    public static DescriptorProtos.MethodOptions.IdempotencyLevel[] values() {
        return (DescriptorProtos.MethodOptions.IdempotencyLevel[])DescriptorProtos.MethodOptions.IdempotencyLevel.$VALUES.clone();
    }
}

