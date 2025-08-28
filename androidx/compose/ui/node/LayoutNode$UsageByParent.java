package androidx.compose.ui.node;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/compose/ui/node/LayoutNode$UsageByParent", "", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "<init>", "(Ljava/lang/String;I)V", "InMeasureBlock", "InLayoutBlock", "NotUsed", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class LayoutNode.UsageByParent extends Enum {
    private static final LayoutNode.UsageByParent[] $VALUES;
    public static final enum LayoutNode.UsageByParent InLayoutBlock;
    public static final enum LayoutNode.UsageByParent InMeasureBlock;
    public static final enum LayoutNode.UsageByParent NotUsed;

    private static final LayoutNode.UsageByParent[] $values() [...] // Inlined contents

    static {
        LayoutNode.UsageByParent.InMeasureBlock = new LayoutNode.UsageByParent("InMeasureBlock", 0);
        LayoutNode.UsageByParent.InLayoutBlock = new LayoutNode.UsageByParent("InLayoutBlock", 1);
        LayoutNode.UsageByParent.NotUsed = new LayoutNode.UsageByParent("NotUsed", 2);
        LayoutNode.UsageByParent.$VALUES = new LayoutNode.UsageByParent[]{LayoutNode.UsageByParent.InMeasureBlock, LayoutNode.UsageByParent.InLayoutBlock, LayoutNode.UsageByParent.NotUsed};
    }

    private LayoutNode.UsageByParent(String s, int v) {
        super(s, v);
    }

    public static LayoutNode.UsageByParent valueOf(String s) {
        return (LayoutNode.UsageByParent)Enum.valueOf(LayoutNode.UsageByParent.class, s);
    }

    public static LayoutNode.UsageByParent[] values() {
        return (LayoutNode.UsageByParent[])LayoutNode.UsageByParent.$VALUES.clone();
    }
}

