package androidx.navigation.serialization;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0018\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Landroidx/navigation/serialization/InternalType;", "", "(Ljava/lang/String;I)V", "INT", "INT_NULLABLE", "BOOL", "BOOL_NULLABLE", "DOUBLE", "DOUBLE_NULLABLE", "FLOAT", "FLOAT_NULLABLE", "LONG", "LONG_NULLABLE", "STRING", "STRING_NULLABLE", "INT_ARRAY", "BOOL_ARRAY", "DOUBLE_ARRAY", "FLOAT_ARRAY", "LONG_ARRAY", "ARRAY", "LIST", "ENUM", "ENUM_NULLABLE", "UNKNOWN", "navigation-common_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class InternalType extends Enum {
    private static final InternalType[] $VALUES;
    public static final enum InternalType ARRAY;
    public static final enum InternalType BOOL;
    public static final enum InternalType BOOL_ARRAY;
    public static final enum InternalType BOOL_NULLABLE;
    public static final enum InternalType DOUBLE;
    public static final enum InternalType DOUBLE_ARRAY;
    public static final enum InternalType DOUBLE_NULLABLE;
    public static final enum InternalType ENUM;
    public static final enum InternalType ENUM_NULLABLE;
    public static final enum InternalType FLOAT;
    public static final enum InternalType FLOAT_ARRAY;
    public static final enum InternalType FLOAT_NULLABLE;
    public static final enum InternalType INT;
    public static final enum InternalType INT_ARRAY;
    public static final enum InternalType INT_NULLABLE;
    public static final enum InternalType LIST;
    public static final enum InternalType LONG;
    public static final enum InternalType LONG_ARRAY;
    public static final enum InternalType LONG_NULLABLE;
    public static final enum InternalType STRING;
    public static final enum InternalType STRING_NULLABLE;
    public static final enum InternalType UNKNOWN;

    private static final InternalType[] $values() [...] // Inlined contents

    static {
        InternalType.INT = new InternalType("INT", 0);
        InternalType.INT_NULLABLE = new InternalType("INT_NULLABLE", 1);
        InternalType.BOOL = new InternalType("BOOL", 2);
        InternalType.BOOL_NULLABLE = new InternalType("BOOL_NULLABLE", 3);
        InternalType.DOUBLE = new InternalType("DOUBLE", 4);
        InternalType.DOUBLE_NULLABLE = new InternalType("DOUBLE_NULLABLE", 5);
        InternalType.FLOAT = new InternalType("FLOAT", 6);
        InternalType.FLOAT_NULLABLE = new InternalType("FLOAT_NULLABLE", 7);
        InternalType.LONG = new InternalType("LONG", 8);
        InternalType.LONG_NULLABLE = new InternalType("LONG_NULLABLE", 9);
        InternalType.STRING = new InternalType("STRING", 10);
        InternalType.STRING_NULLABLE = new InternalType("STRING_NULLABLE", 11);
        InternalType.INT_ARRAY = new InternalType("INT_ARRAY", 12);
        InternalType.BOOL_ARRAY = new InternalType("BOOL_ARRAY", 13);
        InternalType.DOUBLE_ARRAY = new InternalType("DOUBLE_ARRAY", 14);
        InternalType.FLOAT_ARRAY = new InternalType("FLOAT_ARRAY", 15);
        InternalType.LONG_ARRAY = new InternalType("LONG_ARRAY", 16);
        InternalType.ARRAY = new InternalType("ARRAY", 17);
        InternalType.LIST = new InternalType("LIST", 18);
        InternalType.ENUM = new InternalType("ENUM", 19);
        InternalType.ENUM_NULLABLE = new InternalType("ENUM_NULLABLE", 20);
        InternalType.UNKNOWN = new InternalType("UNKNOWN", 21);
        InternalType.$VALUES = new InternalType[]{InternalType.INT, InternalType.INT_NULLABLE, InternalType.BOOL, InternalType.BOOL_NULLABLE, InternalType.DOUBLE, InternalType.DOUBLE_NULLABLE, InternalType.FLOAT, InternalType.FLOAT_NULLABLE, InternalType.LONG, InternalType.LONG_NULLABLE, InternalType.STRING, InternalType.STRING_NULLABLE, InternalType.INT_ARRAY, InternalType.BOOL_ARRAY, InternalType.DOUBLE_ARRAY, InternalType.FLOAT_ARRAY, InternalType.LONG_ARRAY, InternalType.ARRAY, InternalType.LIST, InternalType.ENUM, InternalType.ENUM_NULLABLE, InternalType.UNKNOWN};
    }

    private InternalType(String s, int v) {
        super(s, v);
    }

    public static InternalType valueOf(String s) {
        return (InternalType)Enum.valueOf(InternalType.class, s);
    }

    public static InternalType[] values() {
        return (InternalType[])InternalType.$VALUES.clone();
    }
}

