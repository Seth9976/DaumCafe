package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FeatureSet.RepeatedFieldEncoding extends Enum implements c1 {
    private static final DescriptorProtos.FeatureSet.RepeatedFieldEncoding[] $VALUES = null;
    public static final enum DescriptorProtos.FeatureSet.RepeatedFieldEncoding EXPANDED = null;
    public static final int EXPANDED_VALUE = 2;
    public static final enum DescriptorProtos.FeatureSet.RepeatedFieldEncoding PACKED = null;
    public static final int PACKED_VALUE = 1;
    public static final enum DescriptorProtos.FeatureSet.RepeatedFieldEncoding REPEATED_FIELD_ENCODING_UNKNOWN;
    public static final int REPEATED_FIELD_ENCODING_UNKNOWN_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FeatureSet.RepeatedFieldEncoding.REPEATED_FIELD_ENCODING_UNKNOWN = new DescriptorProtos.FeatureSet.RepeatedFieldEncoding("REPEATED_FIELD_ENCODING_UNKNOWN", 0, 0);
        DescriptorProtos.FeatureSet.RepeatedFieldEncoding.PACKED = new DescriptorProtos.FeatureSet.RepeatedFieldEncoding("PACKED", 1, 1);
        DescriptorProtos.FeatureSet.RepeatedFieldEncoding.EXPANDED = new DescriptorProtos.FeatureSet.RepeatedFieldEncoding("EXPANDED", 2, 2);
        DescriptorProtos.FeatureSet.RepeatedFieldEncoding.$VALUES = new DescriptorProtos.FeatureSet.RepeatedFieldEncoding[]{DescriptorProtos.FeatureSet.RepeatedFieldEncoding.REPEATED_FIELD_ENCODING_UNKNOWN, DescriptorProtos.FeatureSet.RepeatedFieldEncoding.PACKED, DescriptorProtos.FeatureSet.RepeatedFieldEncoding.EXPANDED};
        DescriptorProtos.FeatureSet.RepeatedFieldEncoding.internalValueMap = new Z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FeatureSet.RepeatedFieldEncoding(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FeatureSet.RepeatedFieldEncoding forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FeatureSet.RepeatedFieldEncoding.REPEATED_FIELD_ENCODING_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.FeatureSet.RepeatedFieldEncoding.PACKED;
            }
            case 2: {
                return DescriptorProtos.FeatureSet.RepeatedFieldEncoding.EXPANDED;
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
        return DescriptorProtos.FeatureSet.RepeatedFieldEncoding.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return a0.a;
    }

    @Deprecated
    public static DescriptorProtos.FeatureSet.RepeatedFieldEncoding valueOf(int v) {
        return DescriptorProtos.FeatureSet.RepeatedFieldEncoding.forNumber(v);
    }

    public static DescriptorProtos.FeatureSet.RepeatedFieldEncoding valueOf(String s) {
        return (DescriptorProtos.FeatureSet.RepeatedFieldEncoding)Enum.valueOf(DescriptorProtos.FeatureSet.RepeatedFieldEncoding.class, s);
    }

    public static DescriptorProtos.FeatureSet.RepeatedFieldEncoding[] values() {
        return (DescriptorProtos.FeatureSet.RepeatedFieldEncoding[])DescriptorProtos.FeatureSet.RepeatedFieldEncoding.$VALUES.clone();
    }
}

