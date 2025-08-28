package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.jvm.internal.s;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class AnnotationArgumentsRenderingPolicy extends Enum {
    private static final AnnotationArgumentsRenderingPolicy[] $VALUES;
    public static final enum AnnotationArgumentsRenderingPolicy ALWAYS_PARENTHESIZED;
    public static final enum AnnotationArgumentsRenderingPolicy NO_ARGUMENTS;
    public static final enum AnnotationArgumentsRenderingPolicy UNLESS_EMPTY;
    private final boolean includeAnnotationArguments;
    private final boolean includeEmptyAnnotationArguments;

    private static final AnnotationArgumentsRenderingPolicy[] $values() [...] // Inlined contents

    static {
        AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS = new AnnotationArgumentsRenderingPolicy("NO_ARGUMENTS", 0, false, false, 3, null);
        AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY = new AnnotationArgumentsRenderingPolicy("UNLESS_EMPTY", 1, true, false, 2, null);
        AnnotationArgumentsRenderingPolicy.ALWAYS_PARENTHESIZED = new AnnotationArgumentsRenderingPolicy("ALWAYS_PARENTHESIZED", 2, true, true);
        AnnotationArgumentsRenderingPolicy.$VALUES = new AnnotationArgumentsRenderingPolicy[]{AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS, AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY, AnnotationArgumentsRenderingPolicy.ALWAYS_PARENTHESIZED};
    }

    private AnnotationArgumentsRenderingPolicy(String s, int v, boolean z, boolean z1) {
        super(s, v);
        this.includeAnnotationArguments = z;
        this.includeEmptyAnnotationArguments = z1;
    }

    public AnnotationArgumentsRenderingPolicy(String s, int v, boolean z, boolean z1, int v1, s s1) {
        if((v1 & 1) != 0) {
            z = false;
        }
        if((v1 & 2) != 0) {
            z1 = false;
        }
        this(s, v, z, z1);
    }

    public final boolean getIncludeAnnotationArguments() {
        return this.includeAnnotationArguments;
    }

    public final boolean getIncludeEmptyAnnotationArguments() {
        return this.includeEmptyAnnotationArguments;
    }

    public static AnnotationArgumentsRenderingPolicy valueOf(String s) {
        return (AnnotationArgumentsRenderingPolicy)Enum.valueOf(AnnotationArgumentsRenderingPolicy.class, s);
    }

    public static AnnotationArgumentsRenderingPolicy[] values() {
        return (AnnotationArgumentsRenderingPolicy[])AnnotationArgumentsRenderingPolicy.$VALUES.clone();
    }
}

