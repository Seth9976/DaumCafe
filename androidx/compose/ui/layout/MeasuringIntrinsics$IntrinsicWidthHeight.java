package androidx.compose.ui.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight", "", "Landroidx/compose/ui/layout/MeasuringIntrinsics$IntrinsicWidthHeight;", "<init>", "(Ljava/lang/String;I)V", "Width", "Height", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class MeasuringIntrinsics.IntrinsicWidthHeight extends Enum {
    private static final MeasuringIntrinsics.IntrinsicWidthHeight[] $VALUES;
    public static final enum MeasuringIntrinsics.IntrinsicWidthHeight Height;
    public static final enum MeasuringIntrinsics.IntrinsicWidthHeight Width;

    private static final MeasuringIntrinsics.IntrinsicWidthHeight[] $values() [...] // Inlined contents

    static {
        MeasuringIntrinsics.IntrinsicWidthHeight.Width = new MeasuringIntrinsics.IntrinsicWidthHeight("Width", 0);
        MeasuringIntrinsics.IntrinsicWidthHeight.Height = new MeasuringIntrinsics.IntrinsicWidthHeight("Height", 1);
        MeasuringIntrinsics.IntrinsicWidthHeight.$VALUES = new MeasuringIntrinsics.IntrinsicWidthHeight[]{MeasuringIntrinsics.IntrinsicWidthHeight.Width, MeasuringIntrinsics.IntrinsicWidthHeight.Height};
    }

    private MeasuringIntrinsics.IntrinsicWidthHeight(String s, int v) {
        super(s, v);
    }

    public static MeasuringIntrinsics.IntrinsicWidthHeight valueOf(String s) {
        return (MeasuringIntrinsics.IntrinsicWidthHeight)Enum.valueOf(MeasuringIntrinsics.IntrinsicWidthHeight.class, s);
    }

    public static MeasuringIntrinsics.IntrinsicWidthHeight[] values() {
        return (MeasuringIntrinsics.IntrinsicWidthHeight[])MeasuringIntrinsics.IntrinsicWidthHeight.$VALUES.clone();
    }
}

