package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/selection/DownResolution;", "", "(Ljava/lang/String;I)V", "Up", "Drag", "Timeout", "Cancel", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class DownResolution extends Enum {
    private static final DownResolution[] $VALUES;
    public static final enum DownResolution Cancel;
    public static final enum DownResolution Drag;
    public static final enum DownResolution Timeout;
    public static final enum DownResolution Up;

    private static final DownResolution[] $values() [...] // Inlined contents

    static {
        DownResolution.Up = new DownResolution("Up", 0);
        DownResolution.Drag = new DownResolution("Drag", 1);
        DownResolution.Timeout = new DownResolution("Timeout", 2);
        DownResolution.Cancel = new DownResolution("Cancel", 3);
        DownResolution.$VALUES = new DownResolution[]{DownResolution.Up, DownResolution.Drag, DownResolution.Timeout, DownResolution.Cancel};
    }

    private DownResolution(String s, int v) {
        super(s, v);
    }

    public static DownResolution valueOf(String s) {
        return (DownResolution)Enum.valueOf(DownResolution.class, s);
    }

    public static DownResolution[] values() {
        return (DownResolution[])DownResolution.$VALUES.clone();
    }
}

