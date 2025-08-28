package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FieldOptions.OptionTargetType extends Enum implements c1 {
    private static final DescriptorProtos.FieldOptions.OptionTargetType[] $VALUES = null;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_ENUM = null;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_ENUM_ENTRY = null;
    public static final int TARGET_TYPE_ENUM_ENTRY_VALUE = 7;
    public static final int TARGET_TYPE_ENUM_VALUE = 6;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_EXTENSION_RANGE = null;
    public static final int TARGET_TYPE_EXTENSION_RANGE_VALUE = 2;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_FIELD = null;
    public static final int TARGET_TYPE_FIELD_VALUE = 4;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_FILE = null;
    public static final int TARGET_TYPE_FILE_VALUE = 1;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_MESSAGE = null;
    public static final int TARGET_TYPE_MESSAGE_VALUE = 3;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_METHOD = null;
    public static final int TARGET_TYPE_METHOD_VALUE = 9;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_ONEOF = null;
    public static final int TARGET_TYPE_ONEOF_VALUE = 5;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_SERVICE = null;
    public static final int TARGET_TYPE_SERVICE_VALUE = 8;
    public static final enum DescriptorProtos.FieldOptions.OptionTargetType TARGET_TYPE_UNKNOWN;
    public static final int TARGET_TYPE_UNKNOWN_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_UNKNOWN = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_UNKNOWN", 0, 0);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_FILE = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_FILE", 1, 1);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_EXTENSION_RANGE = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_EXTENSION_RANGE", 2, 2);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_MESSAGE = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_MESSAGE", 3, 3);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_FIELD = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_FIELD", 4, 4);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ONEOF = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_ONEOF", 5, 5);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ENUM = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_ENUM", 6, 6);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ENUM_ENTRY = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_ENUM_ENTRY", 7, 7);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_SERVICE = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_SERVICE", 8, 8);
        DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_METHOD = new DescriptorProtos.FieldOptions.OptionTargetType("TARGET_TYPE_METHOD", 9, 9);
        DescriptorProtos.FieldOptions.OptionTargetType.$VALUES = new DescriptorProtos.FieldOptions.OptionTargetType[]{DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_UNKNOWN, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_FILE, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_EXTENSION_RANGE, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_MESSAGE, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_FIELD, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ONEOF, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ENUM, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ENUM_ENTRY, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_SERVICE, DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_METHOD};
        DescriptorProtos.FieldOptions.OptionTargetType.internalValueMap = new n0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FieldOptions.OptionTargetType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FieldOptions.OptionTargetType forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_UNKNOWN;
            }
            case 1: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_FILE;
            }
            case 2: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_EXTENSION_RANGE;
            }
            case 3: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_MESSAGE;
            }
            case 4: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_FIELD;
            }
            case 5: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ONEOF;
            }
            case 6: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ENUM;
            }
            case 7: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_ENUM_ENTRY;
            }
            case 8: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_SERVICE;
            }
            case 9: {
                return DescriptorProtos.FieldOptions.OptionTargetType.TARGET_TYPE_METHOD;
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
        return DescriptorProtos.FieldOptions.OptionTargetType.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return o0.a;
    }

    @Deprecated
    public static DescriptorProtos.FieldOptions.OptionTargetType valueOf(int v) {
        return DescriptorProtos.FieldOptions.OptionTargetType.forNumber(v);
    }

    public static DescriptorProtos.FieldOptions.OptionTargetType valueOf(String s) {
        return (DescriptorProtos.FieldOptions.OptionTargetType)Enum.valueOf(DescriptorProtos.FieldOptions.OptionTargetType.class, s);
    }

    public static DescriptorProtos.FieldOptions.OptionTargetType[] values() {
        return (DescriptorProtos.FieldOptions.OptionTargetType[])DescriptorProtos.FieldOptions.OptionTargetType.$VALUES.clone();
    }
}

