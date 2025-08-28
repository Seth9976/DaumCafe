package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FieldDescriptorProto.Label extends Enum implements c1 {
    private static final DescriptorProtos.FieldDescriptorProto.Label[] $VALUES = null;
    public static final enum DescriptorProtos.FieldDescriptorProto.Label LABEL_OPTIONAL = null;
    public static final int LABEL_OPTIONAL_VALUE = 1;
    public static final enum DescriptorProtos.FieldDescriptorProto.Label LABEL_REPEATED = null;
    public static final int LABEL_REPEATED_VALUE = 3;
    public static final enum DescriptorProtos.FieldDescriptorProto.Label LABEL_REQUIRED = null;
    public static final int LABEL_REQUIRED_VALUE = 2;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL = new DescriptorProtos.FieldDescriptorProto.Label("LABEL_OPTIONAL", 0, 1);
        DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED = new DescriptorProtos.FieldDescriptorProto.Label("LABEL_REPEATED", 1, 3);
        DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED = new DescriptorProtos.FieldDescriptorProto.Label("LABEL_REQUIRED", 2, 2);
        DescriptorProtos.FieldDescriptorProto.Label.$VALUES = new DescriptorProtos.FieldDescriptorProto.Label[]{DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL, DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED, DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED};
        DescriptorProtos.FieldDescriptorProto.Label.internalValueMap = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FieldDescriptorProto.Label(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FieldDescriptorProto.Label forNumber(int v) {
        switch(v) {
            case 1: {
                return DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
            }
            case 2: {
                return DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED;
            }
            case 3: {
                return DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED;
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
        return DescriptorProtos.FieldDescriptorProto.Label.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return e0.a;
    }

    @Deprecated
    public static DescriptorProtos.FieldDescriptorProto.Label valueOf(int v) {
        return DescriptorProtos.FieldDescriptorProto.Label.forNumber(v);
    }

    public static DescriptorProtos.FieldDescriptorProto.Label valueOf(String s) {
        return (DescriptorProtos.FieldDescriptorProto.Label)Enum.valueOf(DescriptorProtos.FieldDescriptorProto.Label.class, s);
    }

    public static DescriptorProtos.FieldDescriptorProto.Label[] values() {
        return (DescriptorProtos.FieldDescriptorProto.Label[])DescriptorProtos.FieldDescriptorProto.Label.$VALUES.clone();
    }
}

