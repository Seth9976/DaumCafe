package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class NullValue extends Enum implements c1 {
    private static final NullValue[] $VALUES;
    public static final enum NullValue NULL_VALUE;
    public static final int NULL_VALUE_VALUE;
    public static final enum NullValue UNRECOGNIZED;
    private static final d1 internalValueMap;
    private final int value;

    static {
        NullValue.NULL_VALUE = new NullValue("NULL_VALUE", 0, 0);
        NullValue.UNRECOGNIZED = new NullValue("UNRECOGNIZED", 1, -1);
        NullValue.$VALUES = new NullValue[]{NullValue.NULL_VALUE, NullValue.UNRECOGNIZED};
        NullValue.internalValueMap = new S1();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private NullValue(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static NullValue forNumber(int v) {
        return v == 0 ? NullValue.NULL_VALUE : null;
    }

    @Override  // androidx.datastore.preferences.protobuf.c1
    public final int getNumber() {
        if(this == NullValue.UNRECOGNIZED) {
            throw new IllegalArgumentException("Can\'t get the number of an unknown enum value.");
        }
        return this.value;
    }

    public static d1 internalGetValueMap() {
        return NullValue.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return T1.a;
    }

    @Deprecated
    public static NullValue valueOf(int v) {
        return NullValue.forNumber(v);
    }

    public static NullValue valueOf(String s) {
        return (NullValue)Enum.valueOf(NullValue.class, s);
    }

    public static NullValue[] values() {
        return (NullValue[])NullValue.$VALUES.clone();
    }
}

