package androidx.datastore.preferences.protobuf;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic extends Enum implements c1 {
    private static final DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic[] $VALUES = null;
    public static final enum DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic ALIAS = null;
    public static final int ALIAS_VALUE = 2;
    public static final enum DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic NONE = null;
    public static final int NONE_VALUE = 0;
    public static final enum DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic SET = null;
    public static final int SET_VALUE = 1;
    private static final d1 internalValueMap;
    private final int value;

    static {
        DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.NONE = new DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic("NONE", 0, 0);
        DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.SET = new DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic("SET", 1, 1);
        DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.ALIAS = new DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic("ALIAS", 2, 2);
        DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.$VALUES = new DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic[]{DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.NONE, DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.SET, DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.ALIAS};
        DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.internalValueMap = new r0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    private DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic(String s, int v, int v1) {
        super(s, v);
        this.value = v1;
    }

    public static DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic forNumber(int v) {
        switch(v) {
            case 0: {
                return DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.NONE;
            }
            case 1: {
                return DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.SET;
            }
            case 2: {
                return DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.ALIAS;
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
        return DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.internalValueMap;
    }

    public static e1 internalGetVerifier() {
        return s0.a;
    }

    @Deprecated
    public static DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic valueOf(int v) {
        return DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.forNumber(v);
    }

    public static DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic valueOf(String s) {
        return (DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic)Enum.valueOf(DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.class, s);
    }

    public static DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic[] values() {
        return (DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic[])DescriptorProtos.GeneratedCodeInfo.Annotation.Semantic.$VALUES.clone();
    }
}

