package androidx.compose.ui.node;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/node/NodeMeasuringIntrinsics$IntrinsicMinMax", "", "Landroidx/compose/ui/node/NodeMeasuringIntrinsics$IntrinsicMinMax;", "<init>", "(Ljava/lang/String;I)V", "Min", "Max", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class NodeMeasuringIntrinsics.IntrinsicMinMax extends Enum {
    private static final NodeMeasuringIntrinsics.IntrinsicMinMax[] $VALUES;
    public static final enum NodeMeasuringIntrinsics.IntrinsicMinMax Max;
    public static final enum NodeMeasuringIntrinsics.IntrinsicMinMax Min;

    private static final NodeMeasuringIntrinsics.IntrinsicMinMax[] $values() [...] // Inlined contents

    static {
        NodeMeasuringIntrinsics.IntrinsicMinMax.Min = new NodeMeasuringIntrinsics.IntrinsicMinMax("Min", 0);
        NodeMeasuringIntrinsics.IntrinsicMinMax.Max = new NodeMeasuringIntrinsics.IntrinsicMinMax("Max", 1);
        NodeMeasuringIntrinsics.IntrinsicMinMax.$VALUES = new NodeMeasuringIntrinsics.IntrinsicMinMax[]{NodeMeasuringIntrinsics.IntrinsicMinMax.Min, NodeMeasuringIntrinsics.IntrinsicMinMax.Max};
    }

    private NodeMeasuringIntrinsics.IntrinsicMinMax(String s, int v) {
        super(s, v);
    }

    public static NodeMeasuringIntrinsics.IntrinsicMinMax valueOf(String s) {
        return (NodeMeasuringIntrinsics.IntrinsicMinMax)Enum.valueOf(NodeMeasuringIntrinsics.IntrinsicMinMax.class, s);
    }

    public static NodeMeasuringIntrinsics.IntrinsicMinMax[] values() {
        return (NodeMeasuringIntrinsics.IntrinsicMinMax[])NodeMeasuringIntrinsics.IntrinsicMinMax.$VALUES.clone();
    }
}

