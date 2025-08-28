package androidx.compose.ui.graphics;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/graphics/PathIterator$ConicEvaluation", "", "Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "<init>", "(Ljava/lang/String;I)V", "AsConic", "AsQuadratics", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class PathIterator.ConicEvaluation extends Enum {
    private static final PathIterator.ConicEvaluation[] $VALUES;
    public static final enum PathIterator.ConicEvaluation AsConic;
    public static final enum PathIterator.ConicEvaluation AsQuadratics;

    private static final PathIterator.ConicEvaluation[] $values() [...] // Inlined contents

    static {
        PathIterator.ConicEvaluation.AsConic = new PathIterator.ConicEvaluation("AsConic", 0);
        PathIterator.ConicEvaluation.AsQuadratics = new PathIterator.ConicEvaluation("AsQuadratics", 1);
        PathIterator.ConicEvaluation.$VALUES = new PathIterator.ConicEvaluation[]{PathIterator.ConicEvaluation.AsConic, PathIterator.ConicEvaluation.AsQuadratics};
    }

    private PathIterator.ConicEvaluation(String s, int v) {
        super(s, v);
    }

    public static PathIterator.ConicEvaluation valueOf(String s) {
        return (PathIterator.ConicEvaluation)Enum.valueOf(PathIterator.ConicEvaluation.class, s);
    }

    public static PathIterator.ConicEvaluation[] values() {
        return (PathIterator.ConicEvaluation[])PathIterator.ConicEvaluation.$VALUES.clone();
    }
}

