package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Field.Kind extends Enum implements c1 {
    private static final Field.Kind[] $VALUES = null;
    public static final enum Field.Kind TYPE_BOOL = null;
    public static final int TYPE_BOOL_VALUE = 8;
    public static final enum Field.Kind TYPE_BYTES = null;
    public static final int TYPE_BYTES_VALUE = 12;
    public static final enum Field.Kind TYPE_DOUBLE = null;
    public static final int TYPE_DOUBLE_VALUE = 1;
    public static final enum Field.Kind TYPE_ENUM = null;
    public static final int TYPE_ENUM_VALUE = 14;
    public static final enum Field.Kind TYPE_FIXED32 = null;
    public static final int TYPE_FIXED32_VALUE = 7;
    public static final enum Field.Kind TYPE_FIXED64 = null;
    public static final int TYPE_FIXED64_VALUE = 6;
    public static final enum Field.Kind TYPE_FLOAT = null;
    public static final int TYPE_FLOAT_VALUE = 2;
    public static final enum Field.Kind TYPE_GROUP = null;
    public static final int TYPE_GROUP_VALUE = 10;
    public static final enum Field.Kind TYPE_INT32 = null;
    public static final int TYPE_INT32_VALUE = 5;
    public static final enum Field.Kind TYPE_INT64 = null;
    public static final int TYPE_INT64_VALUE = 3;
    public static final enum Field.Kind TYPE_MESSAGE = null;
    public static final int TYPE_MESSAGE_VALUE = 11;
    public static final enum Field.Kind TYPE_SFIXED32 = null;
    public static final int TYPE_SFIXED32_VALUE = 15;
    public static final enum Field.Kind TYPE_SFIXED64 = null;
    public static final int TYPE_SFIXED64_VALUE = 16;
    public static final enum Field.Kind TYPE_SINT32 = null;
    public static final int TYPE_SINT32_VALUE = 17;
    public static final enum Field.Kind TYPE_SINT64 = null;
    public static final int TYPE_SINT64_VALUE = 18;
    public static final enum Field.Kind TYPE_STRING = null;
    public static final int TYPE_STRING_VALUE = 9;
    public static final enum Field.Kind TYPE_UINT32 = null;
    public static final int TYPE_UINT32_VALUE = 13;
    public static final enum Field.Kind TYPE_UINT64 = null;
    public static final int TYPE_UINT64_VALUE = 4;
    public static final enum Field.Kind TYPE_UNKNOWN;
    public static final int TYPE_UNKNOWN_VALUE;
    public static final enum Field.Kind UNRECOGNIZED;
    private static final d1 internalValueMap;
    private final int value;

    static {
        Field.Kind.TYPE_UNKNOWN = new Field.Kind("TYPE_UNKNOWN", 0, 0);
        Field.Kind.TYPE_DOUBLE = new Field.Kind("TYPE_DOUBLE", 1, 1);
        Field.Kind.TYPE_FLOAT = new Field.Kind("TYPE_FLOAT", 2, 2);
        Field.Kind.TYPE_INT64 = new Field.Kind("TYPE_INT64", 3, 3);
        Field.Kind.TYPE_UINT64 = new Field.Kind("TYPE_UINT64", 4, 4);
        Field.Kind.TYPE_INT32 = new Field.Kind("TYPE_INT32", 5, 5);
        Field.Kind.TYPE_FIXED64 = new Field.Kind("TYPE_FIXED64", 6, 6);
        Field.Kind.TYPE_FIXED32 = new Field.Kind("TYPE_FIXED32", 7, 7);
        Field.Kind.TYPE_BOOL = new Field.Kind("TYPE_BOOL", 8, 8);
        Field.Kind.TYPE_STRING = new Field.Kind("TYPE_STRING", 9, 9);
        Field.Kind.TYPE_GROUP = new Field.Kind("TYPE_GROUP", 10, 10);
        Field.Kind.TYPE_MESSAGE = new Field.Kind("TYPE_MESSAGE", 11, 11);
        Field.Kind.TYPE_BYTES = new Field.Kind("TYPE_BYTES", 12, 12);
        Field.Kind.TYPE_UINT32 = new Field.Kind("TYPE_UINT32", 13, 13);
        Field.Kind.TYPE_ENUM = new Field.Kind("TYPE_ENUM", 14, 14);
        Field.Kind.TYPE_SFIXED32 = new Field.Kind("TYPE_SFIXED32", 15, 15);
        Field.Kind.TYPE_SFIXED64 = new Field.Kind("TYPE_SFIXED64", 16, 16);
        Field.Kind.TYPE_SINT32 = new Field.Kind("TYPE_SINT32", 17, 17);
        Field.Kind.TYPE_SINT64 = new Field.Kind("TYPE_SINT64", 18, 18);
        Field.Kind.UNRECOGNIZED = new Field.Kind("UNRECOGNIZED", 19, -1);
        Field.Kind.$VALUES = new Field.Kind[]{Field.Kind.TYPE_UNKNOWN, Field.Kind.TYPE_DOUBLE, Field.Kind.TYPE_FLOAT, Field.Kind.TYPE_INT64, Field.Kind.TYPE_UINT64, Field.Kind.TYPE_INT32, Field.Kind.TYPE_FIXED64, Field.Kind.TYPE_FIXED32, Field.Kind.TYPE_BOOL, Field.Kind.TYPE_STRING, Field.Kind.TYPE_GROUP, Field.Kind.TYPE_MESSAGE, Field.Kind.TYPE_BYTES, Field.Kind.TYPE_UINT32, Field.Kind.TYPE_ENUM, Field.Kind.TYPE_SFIXED32, Field.Kind.TYPE_SFIXED64, Field.Kind.TYPE_SINT32, Field.Kind.TYPE_SINT64, Field.Kind.UNRECOGNIZED};
        Field.Kind.internalValueMap = new G0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private Field.Kind(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static Field.Kind forNumber(int v) {
        switch(v) {
            case 0: {
                return Field.Kind.TYPE_UNKNOWN;
            }
            case 1: {
                return Field.Kind.TYPE_DOUBLE;
            }
            case 2: {
                return Field.Kind.TYPE_FLOAT;
            }
            case 3: {
                return Field.Kind.TYPE_INT64;
            }
            case 4: {
                return Field.Kind.TYPE_UINT64;
            }
            case 5: {
                return Field.Kind.TYPE_INT32;
            }
            case 6: {
                return Field.Kind.TYPE_FIXED64;
            }
            case 7: {
                return Field.Kind.TYPE_FIXED32;
            }
            case 8: {
                return Field.Kind.TYPE_BOOL;
            }
            case 9: {
                return Field.Kind.TYPE_STRING;
            }
            case 10: {
                return Field.Kind.TYPE_GROUP;
            }
            case 11: {
                return Field.Kind.TYPE_MESSAGE;
            }
            case 12: {
                return Field.Kind.TYPE_BYTES;
            }
            case 13: {
                return Field.Kind.TYPE_UINT32;
            }
            case 14: {
                return Field.Kind.TYPE_ENUM;
            }
            case 15: {
                return Field.Kind.TYPE_SFIXED32;
            }
            case 16: {
                return Field.Kind.TYPE_SFIXED64;
            }
            case 17: {
                return Field.Kind.TYPE_SINT32;
            }
            case 18: {
                return Field.Kind.TYPE_SINT64;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.c1
    public final int getNumber() {
        if(this == Field.Kind.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return Field.Kind.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return H0.a;
    }

    @Deprecated
    public static Field.Kind valueOf(int v) {
        return Field.Kind.forNumber(v);
    }

    public static Field.Kind valueOf(String s) {
        return (Field.Kind)Enum.valueOf(Field.Kind.class, s);
    }

    public static Field.Kind[] values() {
        return (Field.Kind[])Field.Kind.$VALUES.clone();
    }
}

