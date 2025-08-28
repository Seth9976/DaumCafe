package androidx.compose.ui.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicMinMax;", "", "(Ljava/lang/String;I)V", "Min", "Max", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class IntrinsicMinMax extends Enum {
    private static final IntrinsicMinMax[] $VALUES;
    public static final enum IntrinsicMinMax Max;
    public static final enum IntrinsicMinMax Min;

    private static final IntrinsicMinMax[] $values() [...] // Inlined contents

    static {
        IntrinsicMinMax.Min = new IntrinsicMinMax("Min", 0);
        IntrinsicMinMax.Max = new IntrinsicMinMax("Max", 1);
        IntrinsicMinMax.$VALUES = new IntrinsicMinMax[]{IntrinsicMinMax.Min, IntrinsicMinMax.Max};
    }

    private IntrinsicMinMax(String s, int v) {
        super(s, v);
    }

    public static IntrinsicMinMax valueOf(String s) {
        return (IntrinsicMinMax)Enum.valueOf(IntrinsicMinMax.class, s);
    }

    public static IntrinsicMinMax[] values() {
        return (IntrinsicMinMax[])IntrinsicMinMax.$VALUES.clone();
    }
}

