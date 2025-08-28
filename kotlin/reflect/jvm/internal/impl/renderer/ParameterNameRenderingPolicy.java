package kotlin.reflect.jvm.internal.impl.renderer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class ParameterNameRenderingPolicy extends Enum {
    private static final ParameterNameRenderingPolicy[] $VALUES;
    public static final enum ParameterNameRenderingPolicy ALL;
    public static final enum ParameterNameRenderingPolicy NONE;
    public static final enum ParameterNameRenderingPolicy ONLY_NON_SYNTHESIZED;

    private static final ParameterNameRenderingPolicy[] $values() [...] // Inlined contents

    static {
        ParameterNameRenderingPolicy.ALL = new ParameterNameRenderingPolicy("ALL", 0);
        ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED = new ParameterNameRenderingPolicy("ONLY_NON_SYNTHESIZED", 1);
        ParameterNameRenderingPolicy.NONE = new ParameterNameRenderingPolicy("NONE", 2);
        ParameterNameRenderingPolicy.$VALUES = new ParameterNameRenderingPolicy[]{ParameterNameRenderingPolicy.ALL, ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED, ParameterNameRenderingPolicy.NONE};
    }

    private ParameterNameRenderingPolicy(String s, int v) {
        super(s, v);
    }

    public static ParameterNameRenderingPolicy valueOf(String s) {
        return (ParameterNameRenderingPolicy)Enum.valueOf(ParameterNameRenderingPolicy.class, s);
    }

    public static ParameterNameRenderingPolicy[] values() {
        return (ParameterNameRenderingPolicy[])ParameterNameRenderingPolicy.$VALUES.clone();
    }
}

