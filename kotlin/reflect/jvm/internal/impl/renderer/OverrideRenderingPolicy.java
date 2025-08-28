package kotlin.reflect.jvm.internal.impl.renderer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class OverrideRenderingPolicy extends Enum {
    private static final OverrideRenderingPolicy[] $VALUES;
    public static final enum OverrideRenderingPolicy RENDER_OPEN;
    public static final enum OverrideRenderingPolicy RENDER_OPEN_OVERRIDE;
    public static final enum OverrideRenderingPolicy RENDER_OVERRIDE;

    private static final OverrideRenderingPolicy[] $values() [...] // Inlined contents

    static {
        OverrideRenderingPolicy.RENDER_OVERRIDE = new OverrideRenderingPolicy("RENDER_OVERRIDE", 0);
        OverrideRenderingPolicy.RENDER_OPEN = new OverrideRenderingPolicy("RENDER_OPEN", 1);
        OverrideRenderingPolicy.RENDER_OPEN_OVERRIDE = new OverrideRenderingPolicy("RENDER_OPEN_OVERRIDE", 2);
        OverrideRenderingPolicy.$VALUES = new OverrideRenderingPolicy[]{OverrideRenderingPolicy.RENDER_OVERRIDE, OverrideRenderingPolicy.RENDER_OPEN, OverrideRenderingPolicy.RENDER_OPEN_OVERRIDE};
    }

    private OverrideRenderingPolicy(String s, int v) {
        super(s, v);
    }

    public static OverrideRenderingPolicy valueOf(String s) {
        return (OverrideRenderingPolicy)Enum.valueOf(OverrideRenderingPolicy.class, s);
    }

    public static OverrideRenderingPolicy[] values() {
        return (OverrideRenderingPolicy[])OverrideRenderingPolicy.$VALUES.clone();
    }
}

