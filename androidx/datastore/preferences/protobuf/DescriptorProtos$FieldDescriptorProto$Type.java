package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FieldDescriptorProto.Type extends Enum implements c1 {
    private static final DescriptorProtos.FieldDescriptorProto.Type[] $VALUES = null;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_BOOL = null;
    public static final int TYPE_BOOL_VALUE = 8;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_BYTES = null;
    public static final int TYPE_BYTES_VALUE = 12;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_DOUBLE = null;
    public static final int TYPE_DOUBLE_VALUE = 1;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_ENUM = null;
    public static final int TYPE_ENUM_VALUE = 14;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_FIXED32 = null;
    public static final int TYPE_FIXED32_VALUE = 7;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_FIXED64 = null;
    public static final int TYPE_FIXED64_VALUE = 6;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_FLOAT = null;
    public static final int TYPE_FLOAT_VALUE = 2;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_GROUP = null;
    public static final int TYPE_GROUP_VALUE = 10;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_INT32 = null;
    public static final int TYPE_INT32_VALUE = 5;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_INT64 = null;
    public static final int TYPE_INT64_VALUE = 3;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_MESSAGE = null;
    public static final int TYPE_MESSAGE_VALUE = 11;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_SFIXED32 = null;
    public static final int TYPE_SFIXED32_VALUE = 15;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_SFIXED64 = null;
    public static final int TYPE_SFIXED64_VALUE = 16;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_SINT32 = null;
    public static final int TYPE_SINT32_VALUE = 17;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_SINT64 = null;
    public static final int TYPE_SINT64_VALUE = 18;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_STRING = null;
    public static final int TYPE_STRING_VALUE = 9;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_UINT32 = null;
    public static final int TYPE_UINT32_VALUE = 13;
    public static final enum DescriptorProtos.FieldDescriptorProto.Type TYPE_UINT64 = null;
    public static final int TYPE_UINT64_VALUE = 4;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_DOUBLE = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_DOUBLE", 0, 1);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_FLOAT = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_FLOAT", 1, 2);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_INT64 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_INT64", 2, 3);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_UINT64 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_UINT64", 3, 4);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_INT32 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_INT32", 4, 5);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_FIXED64 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_FIXED64", 5, 6);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_FIXED32 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_FIXED32", 6, 7);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_BOOL = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_BOOL", 7, 8);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_STRING = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_STRING", 8, 9);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_GROUP = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_GROUP", 9, 10);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_MESSAGE = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_MESSAGE", 10, 11);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_BYTES = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_BYTES", 11, 12);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_UINT32 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_UINT32", 12, 13);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_ENUM = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_ENUM", 13, 14);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_SFIXED32 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_SFIXED32", 14, 15);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_SFIXED64 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_SFIXED64", 15, 16);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_SINT32 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_SINT32", 16, 17);
        DescriptorProtos.FieldDescriptorProto.Type.TYPE_SINT64 = new DescriptorProtos.FieldDescriptorProto.Type("TYPE_SINT64", 17, 18);
        DescriptorProtos.FieldDescriptorProto.Type.$VALUES = new DescriptorProtos.FieldDescriptorProto.Type[]{DescriptorProtos.FieldDescriptorProto.Type.TYPE_DOUBLE, DescriptorProtos.FieldDescriptorProto.Type.TYPE_FLOAT, DescriptorProtos.FieldDescriptorProto.Type.TYPE_INT64, DescriptorProtos.FieldDescriptorProto.Type.TYPE_UINT64, DescriptorProtos.FieldDescriptorProto.Type.TYPE_INT32, DescriptorProtos.FieldDescriptorProto.Type.TYPE_FIXED64, DescriptorProtos.FieldDescriptorProto.Type.TYPE_FIXED32, DescriptorProtos.FieldDescriptorProto.Type.TYPE_BOOL, DescriptorProtos.FieldDescriptorProto.Type.TYPE_STRING, DescriptorProtos.FieldDescriptorProto.Type.TYPE_GROUP, DescriptorProtos.FieldDescriptorProto.Type.TYPE_MESSAGE, DescriptorProtos.FieldDescriptorProto.Type.TYPE_BYTES, DescriptorProtos.FieldDescriptorProto.Type.TYPE_UINT32, DescriptorProtos.FieldDescriptorProto.Type.TYPE_ENUM, DescriptorProtos.FieldDescriptorProto.Type.TYPE_SFIXED32, DescriptorProtos.FieldDescriptorProto.Type.TYPE_SFIXED64, DescriptorProtos.FieldDescriptorProto.Type.TYPE_SINT32, DescriptorProtos.FieldDescriptorProto.Type.TYPE_SINT64};
        DescriptorProtos.FieldDescriptorProto.Type.internalValueMap = new f0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FieldDescriptorProto.Type(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FieldDescriptorProto.Type forNumber(int v) {
        switch(v) {
            case 1: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_DOUBLE;
            }
            case 2: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_FLOAT;
            }
            case 3: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_INT64;
            }
            case 4: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_UINT64;
            }
            case 5: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_INT32;
            }
            case 6: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_FIXED64;
            }
            case 7: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_FIXED32;
            }
            case 8: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_BOOL;
            }
            case 9: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_STRING;
            }
            case 10: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_GROUP;
            }
            case 11: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_MESSAGE;
            }
            case 12: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_BYTES;
            }
            case 13: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_UINT32;
            }
            case 14: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_ENUM;
            }
            case 15: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_SFIXED32;
            }
            case 16: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_SFIXED64;
            }
            case 17: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_SINT32;
            }
            case 18: {
                return DescriptorProtos.FieldDescriptorProto.Type.TYPE_SINT64;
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
        return DescriptorProtos.FieldDescriptorProto.Type.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return g0.a;
    }

    @Deprecated
    public static DescriptorProtos.FieldDescriptorProto.Type valueOf(int v) {
        return DescriptorProtos.FieldDescriptorProto.Type.forNumber(v);
    }

    public static DescriptorProtos.FieldDescriptorProto.Type valueOf(String s) {
        return (DescriptorProtos.FieldDescriptorProto.Type)Enum.valueOf(DescriptorProtos.FieldDescriptorProto.Type.class, s);
    }

    public static DescriptorProtos.FieldDescriptorProto.Type[] values() {
        return (DescriptorProtos.FieldDescriptorProto.Type[])DescriptorProtos.FieldDescriptorProto.Type.$VALUES.clone();
    }
}

