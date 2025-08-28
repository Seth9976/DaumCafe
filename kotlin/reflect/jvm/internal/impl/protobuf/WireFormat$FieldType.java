package kotlin.reflect.jvm.internal.impl.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public class WireFormat.FieldType extends Enum {
    private static final WireFormat.FieldType[] $VALUES;
    public static final enum WireFormat.FieldType BOOL;
    public static final enum WireFormat.FieldType BYTES;
    public static final enum WireFormat.FieldType DOUBLE;
    public static final enum WireFormat.FieldType ENUM;
    public static final enum WireFormat.FieldType FIXED32;
    public static final enum WireFormat.FieldType FIXED64;
    public static final enum WireFormat.FieldType FLOAT;
    public static final enum WireFormat.FieldType GROUP;
    public static final enum WireFormat.FieldType INT32;
    public static final enum WireFormat.FieldType INT64;
    public static final enum WireFormat.FieldType MESSAGE;
    public static final enum WireFormat.FieldType SFIXED32;
    public static final enum WireFormat.FieldType SFIXED64;
    public static final enum WireFormat.FieldType SINT32;
    public static final enum WireFormat.FieldType SINT64;
    public static final enum WireFormat.FieldType STRING;
    public static final enum WireFormat.FieldType UINT32;
    public static final enum WireFormat.FieldType UINT64;
    private final WireFormat.JavaType javaType;
    private final int wireType;

    static {
        WireFormat.FieldType.DOUBLE = new WireFormat.FieldType("DOUBLE", 0, WireFormat.JavaType.DOUBLE, 1);
        WireFormat.FieldType.FLOAT = new WireFormat.FieldType("FLOAT", 1, WireFormat.JavaType.FLOAT, 5);
        WireFormat.FieldType.INT64 = new WireFormat.FieldType("INT64", 2, WireFormat.JavaType.LONG, 0);
        WireFormat.FieldType.UINT64 = new WireFormat.FieldType("UINT64", 3, WireFormat.JavaType.LONG, 0);
        WireFormat.FieldType.INT32 = new WireFormat.FieldType("INT32", 4, WireFormat.JavaType.INT, 0);
        WireFormat.FieldType.FIXED64 = new WireFormat.FieldType("FIXED64", 5, WireFormat.JavaType.LONG, 1);
        WireFormat.FieldType.FIXED32 = new WireFormat.FieldType("FIXED32", 6, WireFormat.JavaType.INT, 5);
        WireFormat.FieldType.BOOL = new WireFormat.FieldType("BOOL", 7, WireFormat.JavaType.BOOLEAN, 0);
        kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.1 wireFormat$FieldType$10 = new WireFormat.FieldType("STRING", 8, WireFormat.JavaType.STRING, 2) {
            {
                super(s, v, wireFormat$JavaType0, v1, null);
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType
            public boolean isPackable() {
                return false;
            }
        };
        WireFormat.FieldType.STRING = wireFormat$FieldType$10;
        kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.2 wireFormat$FieldType$20 = new WireFormat.FieldType("GROUP", 9, WireFormat.JavaType.MESSAGE, 3) {
            {
                super(s, v, wireFormat$JavaType0, v1, null);
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType
            public boolean isPackable() {
                return false;
            }
        };
        WireFormat.FieldType.GROUP = wireFormat$FieldType$20;
        kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.3 wireFormat$FieldType$30 = new WireFormat.FieldType("MESSAGE", 10, WireFormat.JavaType.MESSAGE, 2) {
            {
                super(s, v, wireFormat$JavaType0, v1, null);
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType
            public boolean isPackable() {
                return false;
            }
        };
        WireFormat.FieldType.MESSAGE = wireFormat$FieldType$30;
        kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.4 wireFormat$FieldType$40 = new WireFormat.FieldType("BYTES", 11, WireFormat.JavaType.BYTE_STRING, 2) {
            {
                super(s, v, wireFormat$JavaType0, v1, null);
            }

            @Override  // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType
            public boolean isPackable() {
                return false;
            }
        };
        WireFormat.FieldType.BYTES = wireFormat$FieldType$40;
        WireFormat.FieldType.UINT32 = new WireFormat.FieldType("UINT32", 12, WireFormat.JavaType.INT, 0);
        WireFormat.FieldType.ENUM = new WireFormat.FieldType("ENUM", 13, WireFormat.JavaType.ENUM, 0);
        WireFormat.FieldType.SFIXED32 = new WireFormat.FieldType("SFIXED32", 14, WireFormat.JavaType.INT, 5);
        WireFormat.FieldType.SFIXED64 = new WireFormat.FieldType("SFIXED64", 15, WireFormat.JavaType.LONG, 1);
        WireFormat.FieldType.SINT32 = new WireFormat.FieldType("SINT32", 16, WireFormat.JavaType.INT, 0);
        WireFormat.FieldType.SINT64 = new WireFormat.FieldType("SINT64", 17, WireFormat.JavaType.LONG, 0);
        WireFormat.FieldType.$VALUES = new WireFormat.FieldType[]{WireFormat.FieldType.DOUBLE, WireFormat.FieldType.FLOAT, WireFormat.FieldType.INT64, WireFormat.FieldType.UINT64, WireFormat.FieldType.INT32, WireFormat.FieldType.FIXED64, WireFormat.FieldType.FIXED32, WireFormat.FieldType.BOOL, wireFormat$FieldType$10, wireFormat$FieldType$20, wireFormat$FieldType$30, wireFormat$FieldType$40, WireFormat.FieldType.UINT32, WireFormat.FieldType.ENUM, WireFormat.FieldType.SFIXED32, WireFormat.FieldType.SFIXED64, WireFormat.FieldType.SINT32, WireFormat.FieldType.SINT64};
    }

    private WireFormat.FieldType(String s, int v, WireFormat.JavaType wireFormat$JavaType0, int v1) {
        super(s, v);
        this.javaType = wireFormat$JavaType0;
        this.wireType = v1;
    }

    public WireFormat.FieldType(String s, int v, WireFormat.JavaType wireFormat$JavaType0, int v1, Z z0) {
        this(s, v, wireFormat$JavaType0, v1);
    }

    public WireFormat.JavaType getJavaType() {
        return this.javaType;
    }

    public int getWireType() {
        return this.wireType;
    }

    public boolean isPackable() {
        return true;
    }

    public static WireFormat.FieldType valueOf(String s) {
        return (WireFormat.FieldType)Enum.valueOf(WireFormat.FieldType.class, s);
    }

    public static WireFormat.FieldType[] values() {
        return (WireFormat.FieldType[])WireFormat.FieldType.$VALUES.clone();
    }
}

