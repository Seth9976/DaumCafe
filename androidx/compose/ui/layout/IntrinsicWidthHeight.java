package androidx.compose.ui.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/IntrinsicWidthHeight;", "", "(Ljava/lang/String;I)V", "Width", "Height", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class IntrinsicWidthHeight extends Enum {
    private static final IntrinsicWidthHeight[] $VALUES;
    public static final enum IntrinsicWidthHeight Height;
    public static final enum IntrinsicWidthHeight Width;

    private static final IntrinsicWidthHeight[] $values() [...] // Inlined contents

    static {
        IntrinsicWidthHeight.Width = new IntrinsicWidthHeight("Width", 0);
        IntrinsicWidthHeight.Height = new IntrinsicWidthHeight("Height", 1);
        IntrinsicWidthHeight.$VALUES = new IntrinsicWidthHeight[]{IntrinsicWidthHeight.Width, IntrinsicWidthHeight.Height};
    }

    private IntrinsicWidthHeight(String s, int v) {
        super(s, v);
    }

    public static IntrinsicWidthHeight valueOf(String s) {
        return (IntrinsicWidthHeight)Enum.valueOf(IntrinsicWidthHeight.class, s);
    }

    public static IntrinsicWidthHeight[] values() {
        return (IntrinsicWidthHeight[])IntrinsicWidthHeight.$VALUES.clone();
    }
}

