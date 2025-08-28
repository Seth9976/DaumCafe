package androidx.compose.ui.node;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/node/NodeMeasuringIntrinsics$IntrinsicWidthHeight", "", "Landroidx/compose/ui/node/NodeMeasuringIntrinsics$IntrinsicWidthHeight;", "<init>", "(Ljava/lang/String;I)V", "Width", "Height", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class NodeMeasuringIntrinsics.IntrinsicWidthHeight extends Enum {
    private static final NodeMeasuringIntrinsics.IntrinsicWidthHeight[] $VALUES;
    public static final enum NodeMeasuringIntrinsics.IntrinsicWidthHeight Height;
    public static final enum NodeMeasuringIntrinsics.IntrinsicWidthHeight Width;

    private static final NodeMeasuringIntrinsics.IntrinsicWidthHeight[] $values() [...] // Inlined contents

    static {
        NodeMeasuringIntrinsics.IntrinsicWidthHeight.Width = new NodeMeasuringIntrinsics.IntrinsicWidthHeight("Width", 0);
        NodeMeasuringIntrinsics.IntrinsicWidthHeight.Height = new NodeMeasuringIntrinsics.IntrinsicWidthHeight("Height", 1);
        NodeMeasuringIntrinsics.IntrinsicWidthHeight.$VALUES = new NodeMeasuringIntrinsics.IntrinsicWidthHeight[]{NodeMeasuringIntrinsics.IntrinsicWidthHeight.Width, NodeMeasuringIntrinsics.IntrinsicWidthHeight.Height};
    }

    private NodeMeasuringIntrinsics.IntrinsicWidthHeight(String s, int v) {
        super(s, v);
    }

    public static NodeMeasuringIntrinsics.IntrinsicWidthHeight valueOf(String s) {
        return (NodeMeasuringIntrinsics.IntrinsicWidthHeight)Enum.valueOf(NodeMeasuringIntrinsics.IntrinsicWidthHeight.class, s);
    }

    public static NodeMeasuringIntrinsics.IntrinsicWidthHeight[] values() {
        return (NodeMeasuringIntrinsics.IntrinsicWidthHeight[])NodeMeasuringIntrinsics.IntrinsicWidthHeight.$VALUES.clone();
    }
}

