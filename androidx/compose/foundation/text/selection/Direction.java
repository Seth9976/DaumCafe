package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/selection/Direction;", "", "(Ljava/lang/String;I)V", "BEFORE", "ON", "AFTER", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Direction extends Enum {
    private static final Direction[] $VALUES;
    public static final enum Direction AFTER;
    public static final enum Direction BEFORE;
    public static final enum Direction ON;

    private static final Direction[] $values() [...] // Inlined contents

    static {
        Direction.BEFORE = new Direction("BEFORE", 0);
        Direction.ON = new Direction("ON", 1);
        Direction.AFTER = new Direction("AFTER", 2);
        Direction.$VALUES = new Direction[]{Direction.BEFORE, Direction.ON, Direction.AFTER};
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

