package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxValue;", "", "(Ljava/lang/String;I)V", "StartToEnd", "EndToStart", "Settled", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SwipeToDismissBoxValue extends Enum {
    private static final SwipeToDismissBoxValue[] $VALUES;
    public static final enum SwipeToDismissBoxValue EndToStart;
    public static final enum SwipeToDismissBoxValue Settled;
    public static final enum SwipeToDismissBoxValue StartToEnd;

    private static final SwipeToDismissBoxValue[] $values() [...] // Inlined contents

    static {
        SwipeToDismissBoxValue.StartToEnd = new SwipeToDismissBoxValue("StartToEnd", 0);
        SwipeToDismissBoxValue.EndToStart = new SwipeToDismissBoxValue("EndToStart", 1);
        SwipeToDismissBoxValue.Settled = new SwipeToDismissBoxValue("Settled", 2);
        SwipeToDismissBoxValue.$VALUES = new SwipeToDismissBoxValue[]{SwipeToDismissBoxValue.StartToEnd, SwipeToDismissBoxValue.EndToStart, SwipeToDismissBoxValue.Settled};
    }

    private SwipeToDismissBoxValue(String s, int v) {
        super(s, v);
    }

    public static SwipeToDismissBoxValue valueOf(String s) {
        return (SwipeToDismissBoxValue)Enum.valueOf(SwipeToDismissBoxValue.class, s);
    }

    public static SwipeToDismissBoxValue[] values() {
        return (SwipeToDismissBoxValue[])SwipeToDismissBoxValue.$VALUES.clone();
    }
}

