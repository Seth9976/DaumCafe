package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FieldOptions.CType extends Enum implements c1 {
    private static final DescriptorProtos.FieldOptions.CType[] $VALUES = null;
    public static final enum DescriptorProtos.FieldOptions.CType CORD = null;
    public static final int CORD_VALUE = 1;
    public static final enum DescriptorProtos.FieldOptions.CType STRING = null;
    public static final enum DescriptorProtos.FieldOptions.CType STRING_PIECE = null;
    public static final int STRING_PIECE_VALUE = 2;
    public static final int STRING_VALUE;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FieldOptions.CType.STRING = new DescriptorProtos.FieldOptions.CType("STRING", 0, 0);
        DescriptorProtos.FieldOptions.CType.CORD = new DescriptorProtos.FieldOptions.CType("CORD", 1, 1);
        DescriptorProtos.FieldOptions.CType.STRING_PIECE = new DescriptorProtos.FieldOptions.CType("STRING_PIECE", 2, 2);
        DescriptorProtos.FieldOptions.CType.$VALUES = new DescriptorProtos.FieldOptions.CType[]{DescriptorProtos.FieldOptions.CType.STRING, DescriptorProtos.FieldOptions.CType.CORD, DescriptorProtos.FieldOptions.CType.STRING_PIECE};
        DescriptorProtos.FieldOptions.CType.internalValueMap = new h0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FieldOptions.CType(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FieldOptions.CType forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.FieldOptions.CType.STRING;
            }
            case 1: {
                return DescriptorProtos.FieldOptions.CType.CORD;
            }
            case 2: {
                return DescriptorProtos.FieldOptions.CType.STRING_PIECE;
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
        return DescriptorProtos.FieldOptions.CType.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return i0.a;
    }

    @Deprecated
    public static DescriptorProtos.FieldOptions.CType valueOf(int v) {
        return DescriptorProtos.FieldOptions.CType.forNumber(v);
    }

    public static DescriptorProtos.FieldOptions.CType valueOf(String s) {
        return (DescriptorProtos.FieldOptions.CType)Enum.valueOf(DescriptorProtos.FieldOptions.CType.class, s);
    }

    public static DescriptorProtos.FieldOptions.CType[] values() {
        return (DescriptorProtos.FieldOptions.CType[])DescriptorProtos.FieldOptions.CType.$VALUES.clone();
    }
}

