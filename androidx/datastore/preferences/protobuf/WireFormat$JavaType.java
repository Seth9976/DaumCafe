package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class WireFormat.JavaType extends Enum {
    private static final WireFormat.JavaType[] $VALUES;
    public static final enum WireFormat.JavaType BOOLEAN;
    public static final enum WireFormat.JavaType BYTE_STRING;
    public static final enum WireFormat.JavaType DOUBLE;
    public static final enum WireFormat.JavaType ENUM;
    public static final enum WireFormat.JavaType FLOAT;
    public static final enum WireFormat.JavaType INT;
    public static final enum WireFormat.JavaType LONG;
    public static final enum WireFormat.JavaType MESSAGE;
    public static final enum WireFormat.JavaType STRING;
    private final Object defaultDefault;

    static {
        WireFormat.JavaType.INT = new WireFormat.JavaType("INT", 0, 0);
        WireFormat.JavaType.LONG = new WireFormat.JavaType("LONG", 1, 0L);
        WireFormat.JavaType.FLOAT = new WireFormat.JavaType("FLOAT", 2, 0.0f);
        WireFormat.JavaType.DOUBLE = new WireFormat.JavaType("DOUBLE", 3, 0.0);
        WireFormat.JavaType.BOOLEAN = new WireFormat.JavaType("BOOLEAN", 4, Boolean.FALSE);
        WireFormat.JavaType.STRING = new WireFormat.JavaType("STRING", 5, "");
        WireFormat.JavaType.BYTE_STRING = new WireFormat.JavaType("BYTE_STRING", 6, ByteString.EMPTY);
        WireFormat.JavaType.ENUM = new WireFormat.JavaType("ENUM", 7, null);
        WireFormat.JavaType.MESSAGE = new WireFormat.JavaType("MESSAGE", 8, null);
        WireFormat.JavaType.$VALUES = new WireFormat.JavaType[]{WireFormat.JavaType.INT, WireFormat.JavaType.LONG, WireFormat.JavaType.FLOAT, WireFormat.JavaType.DOUBLE, WireFormat.JavaType.BOOLEAN, WireFormat.JavaType.STRING, WireFormat.JavaType.BYTE_STRING, WireFormat.JavaType.ENUM, WireFormat.JavaType.MESSAGE};
    }

    private WireFormat.JavaType(String s, int v, Object object0) {
        super(s, v);
        this.defaultDefault = object0;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public static WireFormat.JavaType valueOf(String s) {
        return (WireFormat.JavaType)Enum.valueOf(WireFormat.JavaType.class, s);
    }

    public static WireFormat.JavaType[] values() {
        return (WireFormat.JavaType[])WireFormat.JavaType.$VALUES.clone();
    }
}

