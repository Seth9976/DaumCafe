package androidx.compose.foundation.gestures;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/Orientation;", "", "(Ljava/lang/String;I)V", "Vertical", "Horizontal", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class Orientation extends Enum {
    private static final Orientation[] $VALUES;
    public static final enum Orientation Horizontal;
    public static final enum Orientation Vertical;

    private static final Orientation[] $values() [...] // Inlined contents

    static {
        Orientation.Vertical = new Orientation("Vertical", 0);
        Orientation.Horizontal = new Orientation("Horizontal", 1);
        Orientation.$VALUES = new Orientation[]{Orientation.Vertical, Orientation.Horizontal};
    }

    private Orientation(String s, int v) {
        super(s, v);
    }

    public static Orientation valueOf(String s) {
        return (Orientation)Enum.valueOf(Orientation.class, s);
    }

    public static Orientation[] values() {
        return (Orientation[])Orientation.$VALUES.clone();
    }
}

