package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.FileOptions.OptimizeMode extends Enum implements c1 {
    private static final DescriptorProtos.FileOptions.OptimizeMode[] $VALUES = null;
    public static final enum DescriptorProtos.FileOptions.OptimizeMode CODE_SIZE = null;
    public static final int CODE_SIZE_VALUE = 2;
    public static final enum DescriptorProtos.FileOptions.OptimizeMode LITE_RUNTIME = null;
    public static final int LITE_RUNTIME_VALUE = 3;
    public static final enum DescriptorProtos.FileOptions.OptimizeMode SPEED = null;
    public static final int SPEED_VALUE = 1;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.FileOptions.OptimizeMode.SPEED = new DescriptorProtos.FileOptions.OptimizeMode("SPEED", 0, 1);
        DescriptorProtos.FileOptions.OptimizeMode.CODE_SIZE = new DescriptorProtos.FileOptions.OptimizeMode("CODE_SIZE", 1, 2);
        DescriptorProtos.FileOptions.OptimizeMode.LITE_RUNTIME = new DescriptorProtos.FileOptions.OptimizeMode("LITE_RUNTIME", 2, 3);
        DescriptorProtos.FileOptions.OptimizeMode.$VALUES = new DescriptorProtos.FileOptions.OptimizeMode[]{DescriptorProtos.FileOptions.OptimizeMode.SPEED, DescriptorProtos.FileOptions.OptimizeMode.CODE_SIZE, DescriptorProtos.FileOptions.OptimizeMode.LITE_RUNTIME};
        DescriptorProtos.FileOptions.OptimizeMode.internalValueMap = new p0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.FileOptions.OptimizeMode(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.FileOptions.OptimizeMode forNumber(int v) {
        switch(v) {
            case 1: {
                return DescriptorProtos.FileOptions.OptimizeMode.SPEED;
            }
            case 2: {
                return DescriptorProtos.FileOptions.OptimizeMode.CODE_SIZE;
            }
            case 3: {
                return DescriptorProtos.FileOptions.OptimizeMode.LITE_RUNTIME;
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
        return DescriptorProtos.FileOptions.OptimizeMode.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return q0.a;
    }

    @Deprecated
    public static DescriptorProtos.FileOptions.OptimizeMode valueOf(int v) {
        return DescriptorProtos.FileOptions.OptimizeMode.forNumber(v);
    }

    public static DescriptorProtos.FileOptions.OptimizeMode valueOf(String s) {
        return (DescriptorProtos.FileOptions.OptimizeMode)Enum.valueOf(DescriptorProtos.FileOptions.OptimizeMode.class, s);
    }

    public static DescriptorProtos.FileOptions.OptimizeMode[] values() {
        return (DescriptorProtos.FileOptions.OptimizeMode[])DescriptorProtos.FileOptions.OptimizeMode.$VALUES.clone();
    }
}

