package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FeatureSet.EnumType extends Enum implements c1 {
    private static final DescriptorProtos.FeatureSet.EnumType[] $VALUES = null;
    public static final enum DescriptorProtos.FeatureSet.EnumType CLOSED = null;
    public static final int CLOSED_VALUE = 2;
    public static final enum DescriptorProtos.FeatureSet.EnumType ENUM_TYPE_UNKNOWN = null;
    public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
    public static final enum DescriptorProtos.FeatureSet.EnumType OPEN = null;
    public static final int OPEN_VALUE = 1;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FeatureSet.EnumType.ENUM_TYPE_UNKNOWN = new DescriptorProtos.FeatureSet.EnumType("ENUM_TYPE_UNKNOWN", 0, 0);
        DescriptorProtos.FeatureSet.EnumType.OPEN = new DescriptorProtos.FeatureSet.EnumType("OPEN", 1, 1);
        DescriptorProtos.FeatureSet.EnumType.CLOSED = new DescriptorProtos.FeatureSet.EnumType("CLOSED", 2, 2);
        DescriptorProtos.FeatureSet.EnumType.$VALUES = new DescriptorProtos.FeatureSet.EnumType[]{DescriptorProtos.FeatureSet.EnumType.ENUM_TYPE_UNKNOWN, DescriptorProtos.FeatureSet.EnumType.OPEN, DescriptorProtos.FeatureSet.EnumType.CLOSED};
        DescriptorProtos.FeatureSet.EnumType.internalValueMap = new Q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FeatureSet.EnumType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FeatureSet.EnumType forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FeatureSet.EnumType.ENUM_TYPE_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.FeatureSet.EnumType.OPEN;
            }
            case 2: {
                return DescriptorProtos.FeatureSet.EnumType.CLOSED;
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
        return DescriptorProtos.FeatureSet.EnumType.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return S.a;
    }

    @Deprecated
    public static DescriptorProtos.FeatureSet.EnumType valueOf(int v) {
        return DescriptorProtos.FeatureSet.EnumType.forNumber(v);
    }

    public static DescriptorProtos.FeatureSet.EnumType valueOf(String s) {
        return (DescriptorProtos.FeatureSet.EnumType)Enum.valueOf(DescriptorProtos.FeatureSet.EnumType.class, s);
    }

    public static DescriptorProtos.FeatureSet.EnumType[] values() {
        return (DescriptorProtos.FeatureSet.EnumType[])DescriptorProtos.FeatureSet.EnumType.$VALUES.clone();
    }
}

