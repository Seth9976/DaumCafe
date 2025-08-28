package androidx.compose.ui.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax", "", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicMinMax;", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class MeasuringIntrinsics.IntrinsicMinMax extends Enum {
    private static final MeasuringIntrinsics.IntrinsicMinMax[] $VALUES;
    public static final enum MeasuringIntrinsics.IntrinsicMinMax Max;
    public static final enum MeasuringIntrinsics.IntrinsicMinMax Min;

    private static final MeasuringIntrinsics.IntrinsicMinMax[] $values() [...] // Inlined contents

    static {
        MeasuringIntrinsics.IntrinsicMinMax.Min = new MeasuringIntrinsics.IntrinsicMinMax("Min", 0);
        MeasuringIntrinsics.IntrinsicMinMax.Max = new MeasuringIntrinsics.IntrinsicMinMax("Max", 1);
        MeasuringIntrinsics.IntrinsicMinMax.$VALUES = new MeasuringIntrinsics.IntrinsicMinMax[]{MeasuringIntrinsics.IntrinsicMinMax.Min, MeasuringIntrinsics.IntrinsicMinMax.Max};
    }

    private MeasuringIntrinsics.IntrinsicMinMax(String s, int v) {
        super(s, v);
    }

    public static MeasuringIntrinsics.IntrinsicMinMax valueOf(String s) {
        return (MeasuringIntrinsics.IntrinsicMinMax)Enum.valueOf(MeasuringIntrinsics.IntrinsicMinMax.class, s);
    }

    public static MeasuringIntrinsics.IntrinsicMinMax[] values() {
        return (MeasuringIntrinsics.IntrinsicMinMax[])MeasuringIntrinsics.IntrinsicMinMax.$VALUES.clone();
    }
}

