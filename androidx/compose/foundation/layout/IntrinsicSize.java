package androidx.compose.foundation.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicSize;", "", "(Ljava/lang/String;I)V", "Min", "Max", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class IntrinsicSize extends Enum {
    private static final IntrinsicSize[] $VALUES;
    public static final enum IntrinsicSize Max;
    public static final enum IntrinsicSize Min;

    private static final IntrinsicSize[] $values() [...] // Inlined contents

    static {
        IntrinsicSize.Min = new IntrinsicSize("Min", 0);
        IntrinsicSize.Max = new IntrinsicSize("Max", 1);
        IntrinsicSize.$VALUES = new IntrinsicSize[]{IntrinsicSize.Min, IntrinsicSize.Max};
    }

    private IntrinsicSize(String s, int v) {
        super(s, v);
    }

    public static IntrinsicSize valueOf(String s) {
        return (IntrinsicSize)Enum.valueOf(IntrinsicSize.class, s);
    }

    public static IntrinsicSize[] values() {
        return (IntrinsicSize[])IntrinsicSize.$VALUES.clone();
    }
}

