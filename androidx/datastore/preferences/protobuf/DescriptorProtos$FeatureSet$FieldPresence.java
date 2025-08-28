package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FeatureSet.FieldPresence extends Enum implements c1 {
    private static final DescriptorProtos.FeatureSet.FieldPresence[] $VALUES = null;
    public static final enum DescriptorProtos.FeatureSet.FieldPresence EXPLICIT = null;
    public static final int EXPLICIT_VALUE = 1;
    public static final enum DescriptorProtos.FeatureSet.FieldPresence FIELD_PRESENCE_UNKNOWN = null;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final enum DescriptorProtos.FeatureSet.FieldPresence IMPLICIT = null;
    public static final int IMPLICIT_VALUE = 2;
    public static final enum DescriptorProtos.FeatureSet.FieldPresence LEGACY_REQUIRED = null;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FeatureSet.FieldPresence.FIELD_PRESENCE_UNKNOWN = new DescriptorProtos.FeatureSet.FieldPresence("FIELD_PRESENCE_UNKNOWN", 0, 0);
        DescriptorProtos.FeatureSet.FieldPresence.EXPLICIT = new DescriptorProtos.FeatureSet.FieldPresence("EXPLICIT", 1, 1);
        DescriptorProtos.FeatureSet.FieldPresence.IMPLICIT = new DescriptorProtos.FeatureSet.FieldPresence("IMPLICIT", 2, 2);
        DescriptorProtos.FeatureSet.FieldPresence.LEGACY_REQUIRED = new DescriptorProtos.FeatureSet.FieldPresence("LEGACY_REQUIRED", 3, 3);
        DescriptorProtos.FeatureSet.FieldPresence.$VALUES = new DescriptorProtos.FeatureSet.FieldPresence[]{DescriptorProtos.FeatureSet.FieldPresence.FIELD_PRESENCE_UNKNOWN, DescriptorProtos.FeatureSet.FieldPresence.EXPLICIT, DescriptorProtos.FeatureSet.FieldPresence.IMPLICIT, DescriptorProtos.FeatureSet.FieldPresence.LEGACY_REQUIRED};
        DescriptorProtos.FeatureSet.FieldPresence.internalValueMap = new T();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FeatureSet.FieldPresence(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FeatureSet.FieldPresence forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FeatureSet.FieldPresence.FIELD_PRESENCE_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.FeatureSet.FieldPresence.EXPLICIT;
            }
            case 2: {
                return DescriptorProtos.FeatureSet.FieldPresence.IMPLICIT;
            }
            case 3: {
                return DescriptorProtos.FeatureSet.FieldPresence.LEGACY_REQUIRED;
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
        return DescriptorProtos.FeatureSet.FieldPresence.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return U.a;
    }

    @Deprecated
    public static DescriptorProtos.FeatureSet.FieldPresence valueOf(int v) {
        return DescriptorProtos.FeatureSet.FieldPresence.forNumber(v);
    }

    public static DescriptorProtos.FeatureSet.FieldPresence valueOf(String s) {
        return (DescriptorProtos.FeatureSet.FieldPresence)Enum.valueOf(DescriptorProtos.FeatureSet.FieldPresence.class, s);
    }

    public static DescriptorProtos.FeatureSet.FieldPresence[] values() {
        return (DescriptorProtos.FeatureSet.FieldPresence[])DescriptorProtos.FeatureSet.FieldPresence.$VALUES.clone();
    }
}

