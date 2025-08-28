package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FeatureSet.Utf8Validation extends Enum implements c1 {
    private static final DescriptorProtos.FeatureSet.Utf8Validation[] $VALUES = null;
    public static final enum DescriptorProtos.FeatureSet.Utf8Validation NONE = null;
    public static final int NONE_VALUE = 3;
    public static final enum DescriptorProtos.FeatureSet.Utf8Validation UTF8_VALIDATION_UNKNOWN = null;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    public static final enum DescriptorProtos.FeatureSet.Utf8Validation VERIFY = null;
    public static final int VERIFY_VALUE = 2;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FeatureSet.Utf8Validation.UTF8_VALIDATION_UNKNOWN = new DescriptorProtos.FeatureSet.Utf8Validation("UTF8_VALIDATION_UNKNOWN", 0, 0);
        DescriptorProtos.FeatureSet.Utf8Validation.VERIFY = new DescriptorProtos.FeatureSet.Utf8Validation("VERIFY", 1, 2);
        DescriptorProtos.FeatureSet.Utf8Validation.NONE = new DescriptorProtos.FeatureSet.Utf8Validation("NONE", 2, 3);
        DescriptorProtos.FeatureSet.Utf8Validation.$VALUES = new DescriptorProtos.FeatureSet.Utf8Validation[]{DescriptorProtos.FeatureSet.Utf8Validation.UTF8_VALIDATION_UNKNOWN, DescriptorProtos.FeatureSet.Utf8Validation.VERIFY, DescriptorProtos.FeatureSet.Utf8Validation.NONE};
        DescriptorProtos.FeatureSet.Utf8Validation.internalValueMap = new b0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FeatureSet.Utf8Validation(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FeatureSet.Utf8Validation forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FeatureSet.Utf8Validation.UTF8_VALIDATION_UNKNOWN;
            }
            case 2: {
                return DescriptorProtos.FeatureSet.Utf8Validation.VERIFY;
            }
            case 3: {
                return DescriptorProtos.FeatureSet.Utf8Validation.NONE;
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
        return DescriptorProtos.FeatureSet.Utf8Validation.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return c0.a;
    }

    @Deprecated
    public static DescriptorProtos.FeatureSet.Utf8Validation valueOf(int v) {
        return DescriptorProtos.FeatureSet.Utf8Validation.forNumber(v);
    }

    public static DescriptorProtos.FeatureSet.Utf8Validation valueOf(String s) {
        return (DescriptorProtos.FeatureSet.Utf8Validation)Enum.valueOf(DescriptorProtos.FeatureSet.Utf8Validation.class, s);
    }

    public static DescriptorProtos.FeatureSet.Utf8Validation[] values() {
        return (DescriptorProtos.FeatureSet.Utf8Validation[])DescriptorProtos.FeatureSet.Utf8Validation.$VALUES.clone();
    }
}

