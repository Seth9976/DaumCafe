package androidx.compose.foundation.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/layout/Direction;", "", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", "Both", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Direction extends Enum {
    private static final Direction[] $VALUES;
    public static final enum Direction Both;
    public static final enum Direction Horizontal;
    public static final enum Direction Vertical;

    private static final Direction[] $values() [...] // Inlined contents

    static {
        Direction.Vertical = new Direction("Vertical", 0);
        Direction.Horizontal = new Direction("Horizontal", 1);
        Direction.Both = new Direction("Both", 2);
        Direction.$VALUES = new Direction[]{Direction.Vertical, Direction.Horizontal, Direction.Both};
    }

    private Direction(String s, int v) {
        super(s, v);
    }

    public static Direction valueOf(String s) {
        return (Direction)Enum.valueOf(Direction.class, s);
    }

    public static Direction[] values() {
        return (Direction[])Direction.$VALUES.clone();
    }
}

