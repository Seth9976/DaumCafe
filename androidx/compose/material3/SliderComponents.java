package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/SliderComponents;", "", "(Ljava/lang/String;I)V", "THUMB", "TRACK", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class SliderComponents extends Enum {
    private static final SliderComponents[] $VALUES;
    public static final enum SliderComponents THUMB;
    public static final enum SliderComponents TRACK;

    private static final SliderComponents[] $values() [...] // Inlined contents

    static {
        SliderComponents.THUMB = new SliderComponents("THUMB", 0);
        SliderComponents.TRACK = new SliderComponents("TRACK", 1);
        SliderComponents.$VALUES = new SliderComponents[]{SliderComponents.THUMB, SliderComponents.TRACK};
    }

    private SliderComponents(String s, int v) {
        super(s, v);
    }

    public static SliderComponents valueOf(String s) {
        return (SliderComponents)Enum.valueOf(SliderComponents.class, s);
    }

    public static SliderComponents[] values() {
        return (SliderComponents[])SliderComponents.$VALUES.clone();
    }
}

