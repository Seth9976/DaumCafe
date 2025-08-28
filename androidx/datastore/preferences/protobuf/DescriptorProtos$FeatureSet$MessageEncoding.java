package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FeatureSet.MessageEncoding extends Enum implements c1 {
    private static final DescriptorProtos.FeatureSet.MessageEncoding[] $VALUES = null;
    public static final enum DescriptorProtos.FeatureSet.MessageEncoding DELIMITED = null;
    public static final int DELIMITED_VALUE = 2;
    public static final enum DescriptorProtos.FeatureSet.MessageEncoding LENGTH_PREFIXED = null;
    public static final int LENGTH_PREFIXED_VALUE = 1;
    public static final enum DescriptorProtos.FeatureSet.MessageEncoding MESSAGE_ENCODING_UNKNOWN;
    public static final int MESSAGE_ENCODING_UNKNOWN_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FeatureSet.MessageEncoding.MESSAGE_ENCODING_UNKNOWN = new DescriptorProtos.FeatureSet.MessageEncoding("MESSAGE_ENCODING_UNKNOWN", 0, 0);
        DescriptorProtos.FeatureSet.MessageEncoding.LENGTH_PREFIXED = new DescriptorProtos.FeatureSet.MessageEncoding("LENGTH_PREFIXED", 1, 1);
        DescriptorProtos.FeatureSet.MessageEncoding.DELIMITED = new DescriptorProtos.FeatureSet.MessageEncoding("DELIMITED", 2, 2);
        DescriptorProtos.FeatureSet.MessageEncoding.$VALUES = new DescriptorProtos.FeatureSet.MessageEncoding[]{DescriptorProtos.FeatureSet.MessageEncoding.MESSAGE_ENCODING_UNKNOWN, DescriptorProtos.FeatureSet.MessageEncoding.LENGTH_PREFIXED, DescriptorProtos.FeatureSet.MessageEncoding.DELIMITED};
        DescriptorProtos.FeatureSet.MessageEncoding.internalValueMap = new X();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FeatureSet.MessageEncoding(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FeatureSet.MessageEncoding forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FeatureSet.MessageEncoding.MESSAGE_ENCODING_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.FeatureSet.MessageEncoding.LENGTH_PREFIXED;
            }
            case 2: {
                return DescriptorProtos.FeatureSet.MessageEncoding.DELIMITED;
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
        return DescriptorProtos.FeatureSet.MessageEncoding.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return Y.a;
    }

    @Deprecated
    public static DescriptorProtos.FeatureSet.MessageEncoding valueOf(int v) {
        return DescriptorProtos.FeatureSet.MessageEncoding.forNumber(v);
    }

    public static DescriptorProtos.FeatureSet.MessageEncoding valueOf(String s) {
        return (DescriptorProtos.FeatureSet.MessageEncoding)Enum.valueOf(DescriptorProtos.FeatureSet.MessageEncoding.class, s);
    }

    public static DescriptorProtos.FeatureSet.MessageEncoding[] values() {
        return (DescriptorProtos.FeatureSet.MessageEncoding[])DescriptorProtos.FeatureSet.MessageEncoding.$VALUES.clone();
    }
}

