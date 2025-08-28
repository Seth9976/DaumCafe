package androidx.compose.ui.graphics;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/graphics/IntervalTree$TreeColor", "", "Landroidx/compose/ui/graphics/IntervalTree$TreeColor;", "<init>", "(Ljava/lang/String;I)V", "Red", "Black", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class IntervalTree.TreeColor extends Enum {
    private static final IntervalTree.TreeColor[] $VALUES;
    public static final enum IntervalTree.TreeColor Black;
    public static final enum IntervalTree.TreeColor Red;

    private static final IntervalTree.TreeColor[] $values() [...] // Inlined contents

    static {
        IntervalTree.TreeColor.Red = new IntervalTree.TreeColor("Red", 0);
        IntervalTree.TreeColor.Black = new IntervalTree.TreeColor("Black", 1);
        IntervalTree.TreeColor.$VALUES = new IntervalTree.TreeColor[]{IntervalTree.TreeColor.Red, IntervalTree.TreeColor.Black};
    }

    private IntervalTree.TreeColor(String s, int v) {
        super(s, v);
    }

    public static IntervalTree.TreeColor valueOf(String s) {
        return (IntervalTree.TreeColor)Enum.valueOf(IntervalTree.TreeColor.class, s);
    }

    public static IntervalTree.TreeColor[] values() {
        return (IntervalTree.TreeColor[])IntervalTree.TreeColor.$VALUES.clone();
    }
}

