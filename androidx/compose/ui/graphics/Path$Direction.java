package androidx.compose.ui.graphics;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/graphics/Path$Direction", "", "Landroidx/compose/ui/graphics/Path$Direction;", "<init>", "(Ljava/lang/String;I)V", "CounterClockwise", "Clockwise", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Path.Direction extends Enum {
    private static final Path.Direction[] $VALUES;
    public static final enum Path.Direction Clockwise;
    public static final enum Path.Direction CounterClockwise;

    private static final Path.Direction[] $values() [...] // Inlined contents

    static {
        Path.Direction.CounterClockwise = new Path.Direction("CounterClockwise", 0);
        Path.Direction.Clockwise = new Path.Direction("Clockwise", 1);
        Path.Direction.$VALUES = new Path.Direction[]{Path.Direction.CounterClockwise, Path.Direction.Clockwise};
    }

    private Path.Direction(String s, int v) {
        super(s, v);
    }

    public static Path.Direction valueOf(String s) {
        return (Path.Direction)Enum.valueOf(Path.Direction.class, s);
    }

    public static Path.Direction[] values() {
        return (Path.Direction[])Path.Direction.$VALUES.clone();
    }
}

