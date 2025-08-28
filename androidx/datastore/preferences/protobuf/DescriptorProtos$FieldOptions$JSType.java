package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FieldOptions.JSType extends Enum implements c1 {
    private static final DescriptorProtos.FieldOptions.JSType[] $VALUES = null;
    public static final enum DescriptorProtos.FieldOptions.JSType JS_NORMAL = null;
    public static final int JS_NORMAL_VALUE = 0;
    public static final enum DescriptorProtos.FieldOptions.JSType JS_NUMBER = null;
    public static final int JS_NUMBER_VALUE = 2;
    public static final enum DescriptorProtos.FieldOptions.JSType JS_STRING = null;
    public static final int JS_STRING_VALUE = 1;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FieldOptions.JSType.JS_NORMAL = new DescriptorProtos.FieldOptions.JSType("JS_NORMAL", 0, 0);
        DescriptorProtos.FieldOptions.JSType.JS_STRING = new DescriptorProtos.FieldOptions.JSType("JS_STRING", 1, 1);
        DescriptorProtos.FieldOptions.JSType.JS_NUMBER = new DescriptorProtos.FieldOptions.JSType("JS_NUMBER", 2, 2);
        DescriptorProtos.FieldOptions.JSType.$VALUES = new DescriptorProtos.FieldOptions.JSType[]{DescriptorProtos.FieldOptions.JSType.JS_NORMAL, DescriptorProtos.FieldOptions.JSType.JS_STRING, DescriptorProtos.FieldOptions.JSType.JS_NUMBER};
        DescriptorProtos.FieldOptions.JSType.internalValueMap = new j0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FieldOptions.JSType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FieldOptions.JSType forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FieldOptions.JSType.JS_NORMAL;
            }
            case 1: {
                return DescriptorProtos.FieldOptions.JSType.JS_STRING;
            }
            case 2: {
                return DescriptorProtos.FieldOptions.JSType.JS_NUMBER;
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
        return DescriptorProtos.FieldOptions.JSType.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return k0.a;
    }

    @Deprecated
    public static DescriptorProtos.FieldOptions.JSType valueOf(int v) {
        return DescriptorProtos.FieldOptions.JSType.forNumber(v);
    }

    public static DescriptorProtos.FieldOptions.JSType valueOf(String s) {
        return (DescriptorProtos.FieldOptions.JSType)Enum.valueOf(DescriptorProtos.FieldOptions.JSType.class, s);
    }

    public static DescriptorProtos.FieldOptions.JSType[] values() {
        return (DescriptorProtos.FieldOptions.JSType[])DescriptorProtos.FieldOptions.JSType.$VALUES.clone();
    }
}

