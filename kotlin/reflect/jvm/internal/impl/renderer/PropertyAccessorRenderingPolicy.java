package kotlin.reflect.jvm.internal.impl.renderer;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class PropertyAccessorRenderingPolicy extends Enum {
    private static final PropertyAccessorRenderingPolicy[] $VALUES;
    public static final enum PropertyAccessorRenderingPolicy DEBUG;
    public static final enum PropertyAccessorRenderingPolicy NONE;
    public static final enum PropertyAccessorRenderingPolicy PRETTY;

    private static final PropertyAccessorRenderingPolicy[] $values() [...] // Inlined contents

    static {
        PropertyAccessorRenderingPolicy.PRETTY = new PropertyAccessorRenderingPolicy("PRETTY", 0);
        PropertyAccessorRenderingPolicy.DEBUG = new PropertyAccessorRenderingPolicy("DEBUG", 1);
        PropertyAccessorRenderingPolicy.NONE = new PropertyAccessorRenderingPolicy("NONE", 2);
        PropertyAccessorRenderingPolicy.$VALUES = new PropertyAccessorRenderingPolicy[]{PropertyAccessorRenderingPolicy.PRETTY, PropertyAccessorRenderingPolicy.DEBUG, PropertyAccessorRenderingPolicy.NONE};
    }

    private PropertyAccessorRenderingPolicy(String s, int v) {
        super(s, v);
    }

    public static PropertyAccessorRenderingPolicy valueOf(String s) {
        return (PropertyAccessorRenderingPolicy)Enum.valueOf(PropertyAccessorRenderingPolicy.class, s);
    }

    public static PropertyAccessorRenderingPolicy[] values() {
        return (PropertyAccessorRenderingPolicy[])PropertyAccessorRenderingPolicy.$VALUES.clone();
    }
}

