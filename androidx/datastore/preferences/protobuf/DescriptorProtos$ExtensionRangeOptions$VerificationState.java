package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.ExtensionRangeOptions.VerificationState extends Enum implements c1 {
    private static final DescriptorProtos.ExtensionRangeOptions.VerificationState[] $VALUES = null;
    public static final enum DescriptorProtos.ExtensionRangeOptions.VerificationState DECLARATION = null;
    public static final int DECLARATION_VALUE = 0;
    public static final enum DescriptorProtos.ExtensionRangeOptions.VerificationState UNVERIFIED = null;
    public static final int UNVERIFIED_VALUE = 1;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.ExtensionRangeOptions.VerificationState.DECLARATION = new DescriptorProtos.ExtensionRangeOptions.VerificationState("DECLARATION", 0, 0);
        DescriptorProtos.ExtensionRangeOptions.VerificationState.UNVERIFIED = new DescriptorProtos.ExtensionRangeOptions.VerificationState("UNVERIFIED", 1, 1);
        DescriptorProtos.ExtensionRangeOptions.VerificationState.$VALUES = new DescriptorProtos.ExtensionRangeOptions.VerificationState[]{DescriptorProtos.ExtensionRangeOptions.VerificationState.DECLARATION, DescriptorProtos.ExtensionRangeOptions.VerificationState.UNVERIFIED};
        DescriptorProtos.ExtensionRangeOptions.VerificationState.internalValueMap = new O();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.ExtensionRangeOptions.VerificationState(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.ExtensionRangeOptions.VerificationState forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.ExtensionRangeOptions.VerificationState.DECLARATION;
            }
            case 1: {
                return DescriptorProtos.ExtensionRangeOptions.VerificationState.UNVERIFIED;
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
        return DescriptorProtos.ExtensionRangeOptions.VerificationState.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return P.a;
    }

    @Deprecated
    public static DescriptorProtos.ExtensionRangeOptions.VerificationState valueOf(int v) {
        return DescriptorProtos.ExtensionRangeOptions.VerificationState.forNumber(v);
    }

    public static DescriptorProtos.ExtensionRangeOptions.VerificationState valueOf(String s) {
        return (DescriptorProtos.ExtensionRangeOptions.VerificationState)Enum.valueOf(DescriptorProtos.ExtensionRangeOptions.VerificationState.class, s);
    }

    public static DescriptorProtos.ExtensionRangeOptions.VerificationState[] values() {
        return (DescriptorProtos.ExtensionRangeOptions.VerificationState[])DescriptorProtos.ExtensionRangeOptions.VerificationState.$VALUES.clone();
    }
}

