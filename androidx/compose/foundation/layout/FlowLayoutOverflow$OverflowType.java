package androidx.compose.foundation.layout;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"androidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType", "", "Landroidx/compose/foundation/layout/FlowLayoutOverflow$OverflowType;", "<init>", "(Ljava/lang/String;I)V", "Visible", "Clip", "ExpandIndicator", "ExpandOrCollapseIndicator", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class FlowLayoutOverflow.OverflowType extends Enum {
    private static final FlowLayoutOverflow.OverflowType[] $VALUES;
    public static final enum FlowLayoutOverflow.OverflowType Clip;
    public static final enum FlowLayoutOverflow.OverflowType ExpandIndicator;
    public static final enum FlowLayoutOverflow.OverflowType ExpandOrCollapseIndicator;
    public static final enum FlowLayoutOverflow.OverflowType Visible;

    private static final FlowLayoutOverflow.OverflowType[] $values() [...] // Inlined contents

    static {
        FlowLayoutOverflow.OverflowType.Visible = new FlowLayoutOverflow.OverflowType("Visible", 0);
        FlowLayoutOverflow.OverflowType.Clip = new FlowLayoutOverflow.OverflowType("Clip", 1);
        FlowLayoutOverflow.OverflowType.ExpandIndicator = new FlowLayoutOverflow.OverflowType("ExpandIndicator", 2);
        FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator = new FlowLayoutOverflow.OverflowType("ExpandOrCollapseIndicator", 3);
        FlowLayoutOverflow.OverflowType.$VALUES = new FlowLayoutOverflow.OverflowType[]{FlowLayoutOverflow.OverflowType.Visible, FlowLayoutOverflow.OverflowType.Clip, FlowLayoutOverflow.OverflowType.ExpandIndicator, FlowLayoutOverflow.OverflowType.ExpandOrCollapseIndicator};
    }

    private FlowLayoutOverflow.OverflowType(String s, int v) {
        super(s, v);
    }

    public static FlowLayoutOverflow.OverflowType valueOf(String s) {
        return (FlowLayoutOverflow.OverflowType)Enum.valueOf(FlowLayoutOverflow.OverflowType.class, s);
    }

    public static FlowLayoutOverflow.OverflowType[] values() {
        return (FlowLayoutOverflow.OverflowType[])FlowLayoutOverflow.OverflowType.$VALUES.clone();
    }
}

