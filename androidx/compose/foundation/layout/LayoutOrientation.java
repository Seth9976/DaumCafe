package androidx.compose.foundation.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/LayoutOrientation;", "", "(Ljava/lang/String;I)V", "Horizontal", "Vertical", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class LayoutOrientation extends Enum {
    private static final LayoutOrientation[] $VALUES;
    public static final enum LayoutOrientation Horizontal;
    public static final enum LayoutOrientation Vertical;

    private static final LayoutOrientation[] $values() [...] // Inlined contents

    static {
        LayoutOrientation.Horizontal = new LayoutOrientation("Horizontal", 0);
        LayoutOrientation.Vertical = new LayoutOrientation("Vertical", 1);
        LayoutOrientation.$VALUES = new LayoutOrientation[]{LayoutOrientation.Horizontal, LayoutOrientation.Vertical};
    }

    private LayoutOrientation(String s, int v) {
        super(s, v);
    }

    public static LayoutOrientation valueOf(String s) {
        return (LayoutOrientation)Enum.valueOf(LayoutOrientation.class, s);
    }

    public static LayoutOrientation[] values() {
        return (LayoutOrientation[])LayoutOrientation.$VALUES.clone();
    }
}

