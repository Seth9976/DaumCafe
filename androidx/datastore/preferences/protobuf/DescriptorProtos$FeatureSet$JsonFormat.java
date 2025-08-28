package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FeatureSet.JsonFormat extends Enum implements c1 {
    private static final DescriptorProtos.FeatureSet.JsonFormat[] $VALUES = null;
    public static final enum DescriptorProtos.FeatureSet.JsonFormat ALLOW = null;
    public static final int ALLOW_VALUE = 1;
    public static final enum DescriptorProtos.FeatureSet.JsonFormat JSON_FORMAT_UNKNOWN = null;
    public static final int JSON_FORMAT_UNKNOWN_VALUE = 0;
    public static final enum DescriptorProtos.FeatureSet.JsonFormat LEGACY_BEST_EFFORT = null;
    public static final int LEGACY_BEST_EFFORT_VALUE = 2;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FeatureSet.JsonFormat.JSON_FORMAT_UNKNOWN = new DescriptorProtos.FeatureSet.JsonFormat("JSON_FORMAT_UNKNOWN", 0, 0);
        DescriptorProtos.FeatureSet.JsonFormat.ALLOW = new DescriptorProtos.FeatureSet.JsonFormat("ALLOW", 1, 1);
        DescriptorProtos.FeatureSet.JsonFormat.LEGACY_BEST_EFFORT = new DescriptorProtos.FeatureSet.JsonFormat("LEGACY_BEST_EFFORT", 2, 2);
        DescriptorProtos.FeatureSet.JsonFormat.$VALUES = new DescriptorProtos.FeatureSet.JsonFormat[]{DescriptorProtos.FeatureSet.JsonFormat.JSON_FORMAT_UNKNOWN, DescriptorProtos.FeatureSet.JsonFormat.ALLOW, DescriptorProtos.FeatureSet.JsonFormat.LEGACY_BEST_EFFORT};
        DescriptorProtos.FeatureSet.JsonFormat.internalValueMap = new V();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FeatureSet.JsonFormat(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FeatureSet.JsonFormat forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FeatureSet.JsonFormat.JSON_FORMAT_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.FeatureSet.JsonFormat.ALLOW;
            }
            case 2: {
                return DescriptorProtos.FeatureSet.JsonFormat.LEGACY_BEST_EFFORT;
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
        return DescriptorProtos.FeatureSet.JsonFormat.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return W.a;
    }

    @Deprecated
    public static DescriptorProtos.FeatureSet.JsonFormat valueOf(int v) {
        return DescriptorProtos.FeatureSet.JsonFormat.forNumber(v);
    }

    public static DescriptorProtos.FeatureSet.JsonFormat valueOf(String s) {
        return (DescriptorProtos.FeatureSet.JsonFormat)Enum.valueOf(DescriptorProtos.FeatureSet.JsonFormat.class, s);
    }

    public static DescriptorProtos.FeatureSet.JsonFormat[] values() {
        return (DescriptorProtos.FeatureSet.JsonFormat[])DescriptorProtos.FeatureSet.JsonFormat.$VALUES.clone();
    }
}

