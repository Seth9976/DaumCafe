package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/RangeSliderComponents;", "", "(Ljava/lang/String;I)V", "ENDTHUMB", "STARTTHUMB", "TRACK", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class RangeSliderComponents extends Enum {
    private static final RangeSliderComponents[] $VALUES;
    public static final enum RangeSliderComponents ENDTHUMB;
    public static final enum RangeSliderComponents STARTTHUMB;
    public static final enum RangeSliderComponents TRACK;

    private static final RangeSliderComponents[] $values() [...] // Inlined contents

    static {
        RangeSliderComponents.ENDTHUMB = new RangeSliderComponents("ENDTHUMB", 0);
        RangeSliderComponents.STARTTHUMB = new RangeSliderComponents("STARTTHUMB", 1);
        RangeSliderComponents.TRACK = new RangeSliderComponents("TRACK", 2);
        RangeSliderComponents.$VALUES = new RangeSliderComponents[]{RangeSliderComponents.ENDTHUMB, RangeSliderComponents.STARTTHUMB, RangeSliderComponents.TRACK};
    }

    private RangeSliderComponents(String s, int v) {
        super(s, v);
    }

    public static RangeSliderComponents valueOf(String s) {
        return (RangeSliderComponents)Enum.valueOf(RangeSliderComponents.class, s);
    }

    public static RangeSliderComponents[] values() {
        return (RangeSliderComponents[])RangeSliderComponents.$VALUES.clone();
    }
}

