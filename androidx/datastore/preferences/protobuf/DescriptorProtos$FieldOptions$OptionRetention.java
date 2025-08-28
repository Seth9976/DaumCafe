package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FieldOptions.OptionRetention extends Enum implements c1 {
    private static final DescriptorProtos.FieldOptions.OptionRetention[] $VALUES = null;
    public static final enum DescriptorProtos.FieldOptions.OptionRetention RETENTION_RUNTIME = null;
    public static final int RETENTION_RUNTIME_VALUE = 1;
    public static final enum DescriptorProtos.FieldOptions.OptionRetention RETENTION_SOURCE = null;
    public static final int RETENTION_SOURCE_VALUE = 2;
    public static final enum DescriptorProtos.FieldOptions.OptionRetention RETENTION_UNKNOWN;
    public static final int RETENTION_UNKNOWN_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FieldOptions.OptionRetention.RETENTION_UNKNOWN = new DescriptorProtos.FieldOptions.OptionRetention("RETENTION_UNKNOWN", 0, 0);
        DescriptorProtos.FieldOptions.OptionRetention.RETENTION_RUNTIME = new DescriptorProtos.FieldOptions.OptionRetention("RETENTION_RUNTIME", 1, 1);
        DescriptorProtos.FieldOptions.OptionRetention.RETENTION_SOURCE = new DescriptorProtos.FieldOptions.OptionRetention("RETENTION_SOURCE", 2, 2);
        DescriptorProtos.FieldOptions.OptionRetention.$VALUES = new DescriptorProtos.FieldOptions.OptionRetention[]{DescriptorProtos.FieldOptions.OptionRetention.RETENTION_UNKNOWN, DescriptorProtos.FieldOptions.OptionRetention.RETENTION_RUNTIME, DescriptorProtos.FieldOptions.OptionRetention.RETENTION_SOURCE};
        DescriptorProtos.FieldOptions.OptionRetention.internalValueMap = new l0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FieldOptions.OptionRetention(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FieldOptions.OptionRetention forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FieldOptions.OptionRetention.RETENTION_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.FieldOptions.OptionRetention.RETENTION_RUNTIME;
            }
            case 2: {
                return DescriptorProtos.FieldOptions.OptionRetention.RETENTION_SOURCE;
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
        return DescriptorProtos.FieldOptions.OptionRetention.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return m0.a;
    }

    @Deprecated
    public static DescriptorProtos.FieldOptions.OptionRetention valueOf(int v) {
        return DescriptorProtos.FieldOptions.OptionRetention.forNumber(v);
    }

    public static DescriptorProtos.FieldOptions.OptionRetention valueOf(String s) {
        return (DescriptorProtos.FieldOptions.OptionRetention)Enum.valueOf(DescriptorProtos.FieldOptions.OptionRetention.class, s);
    }

    public static DescriptorProtos.FieldOptions.OptionRetention[] values() {
        return (DescriptorProtos.FieldOptions.OptionRetention[])DescriptorProtos.FieldOptions.OptionRetention.$VALUES.clone();
    }
}

