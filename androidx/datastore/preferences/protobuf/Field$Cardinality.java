package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class Field.Cardinality extends Enum implements c1 {
    private static final Field.Cardinality[] $VALUES = null;
    public static final enum Field.Cardinality CARDINALITY_OPTIONAL = null;
    public static final int CARDINALITY_OPTIONAL_VALUE = 1;
    public static final enum Field.Cardinality CARDINALITY_REPEATED = null;
    public static final int CARDINALITY_REPEATED_VALUE = 3;
    public static final enum Field.Cardinality CARDINALITY_REQUIRED = null;
    public static final int CARDINALITY_REQUIRED_VALUE = 2;
    public static final enum Field.Cardinality CARDINALITY_UNKNOWN;
    public static final int CARDINALITY_UNKNOWN_VALUE;
    public static final enum Field.Cardinality UNRECOGNIZED;
    private static final d1 internalValueMap;
    private final int value;

    static {
        Field.Cardinality.CARDINALITY_UNKNOWN = new Field.Cardinality("CARDINALITY_UNKNOWN", 0, 0);
        Field.Cardinality.CARDINALITY_OPTIONAL = new Field.Cardinality("CARDINALITY_OPTIONAL", 1, 1);
        Field.Cardinality.CARDINALITY_REQUIRED = new Field.Cardinality("CARDINALITY_REQUIRED", 2, 2);
        Field.Cardinality.CARDINALITY_REPEATED = new Field.Cardinality("CARDINALITY_REPEATED", 3, 3);
        Field.Cardinality.UNRECOGNIZED = new Field.Cardinality("UNRECOGNIZED", 4, -1);
        Field.Cardinality.$VALUES = new Field.Cardinality[]{Field.Cardinality.CARDINALITY_UNKNOWN, Field.Cardinality.CARDINALITY_OPTIONAL, Field.Cardinality.CARDINALITY_REQUIRED, Field.Cardinality.CARDINALITY_REPEATED, Field.Cardinality.UNRECOGNIZED};
        Field.Cardinality.internalValueMap = new E0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private Field.Cardinality(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static Field.Cardinality forNumber(int v) {
        switch(v) {
            case 0: {
                return Field.Cardinality.CARDINALITY_UNKNOWN;
            }
            case 1: {
                return Field.Cardinality.CARDINALITY_OPTIONAL;
            }
            case 2: {
                return Field.Cardinality.CARDINALITY_REQUIRED;
            }
            case 3: {
                return Field.Cardinality.CARDINALITY_REPEATED;
            }
            default: {
                return null;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.c1
    public final int getNumber() {
        if(this == Field.Cardinality.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return Field.Cardinality.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return F0.a;
    }

    @Deprecated
    public static Field.Cardinality valueOf(int v) {
        return Field.Cardinality.forNumber(v);
    }

    public static Field.Cardinality valueOf(String s) {
        return (Field.Cardinality)Enum.valueOf(Field.Cardinality.class, s);
    }

    public static Field.Cardinality[] values() {
        return (Field.Cardinality[])Field.Cardinality.$VALUES.clone();
    }
}

