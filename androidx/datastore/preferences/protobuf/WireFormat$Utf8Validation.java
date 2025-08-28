package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class WireFormat.Utf8Validation extends Enum {
    private static final WireFormat.Utf8Validation[] $VALUES;
    public static final enum WireFormat.Utf8Validation LAZY;
    public static final enum WireFormat.Utf8Validation LOOSE;
    public static final enum WireFormat.Utf8Validation STRICT;

    static {
        androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.1 wireFormat$Utf8Validation$10 = new WireFormat.Utf8Validation("LOOSE", 0) {
            {
                super(s, v, null);
            }

            @Override  // androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation
            public Object readString(A a0) {
                return a0.readString();
            }
        };
        WireFormat.Utf8Validation.LOOSE = wireFormat$Utf8Validation$10;
        androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.2 wireFormat$Utf8Validation$20 = new WireFormat.Utf8Validation("STRICT", 1) {
            {
                super(s, v, null);
            }

            @Override  // androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation
            public Object readString(A a0) {
                return a0.readStringRequireUtf8();
            }
        };
        WireFormat.Utf8Validation.STRICT = wireFormat$Utf8Validation$20;
        androidx.datastore.preferences.protobuf.WireFormat.Utf8Validation.3 wireFormat$Utf8Validation$30 = new WireFormat.Utf8Validation("LAZY", 2) {
            {
                super(s, v, null);
            }

            @Override  // androidx.datastore.preferences.protobuf.WireFormat$Utf8Validation
            public Object readString(A a0) {
                return a0.readBytes();
            }
        };
        WireFormat.Utf8Validation.LAZY = wireFormat$Utf8Validation$30;
        WireFormat.Utf8Validation.$VALUES = new WireFormat.Utf8Validation[]{wireFormat$Utf8Validation$10, wireFormat$Utf8Validation$20, wireFormat$Utf8Validation$30};
    }

    private WireFormat.Utf8Validation(String s, int v) {
        super(s, v);
    }

    public WireFormat.Utf8Validation(String s, int v, G2 g20) {
        this(s, v);
    }

    public abstract Object readString(A arg1);

    public static WireFormat.Utf8Validation valueOf(String s) {
        return (WireFormat.Utf8Validation)Enum.valueOf(WireFormat.Utf8Validation.class, s);
    }

    public static WireFormat.Utf8Validation[] values() {
        return (WireFormat.Utf8Validation[])WireFormat.Utf8Validation.$VALUES.clone();
    }
}

