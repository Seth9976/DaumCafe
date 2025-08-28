package androidx.compose.ui.node;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"androidx/compose/ui/node/LayoutNode$LayoutState", "", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "<init>", "(Ljava/lang/String;I)V", "Measuring", "LookaheadMeasuring", "LayingOut", "LookaheadLayingOut", "Idle", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class LayoutNode.LayoutState extends Enum {
    private static final LayoutNode.LayoutState[] $VALUES;
    public static final enum LayoutNode.LayoutState Idle;
    public static final enum LayoutNode.LayoutState LayingOut;
    public static final enum LayoutNode.LayoutState LookaheadLayingOut;
    public static final enum LayoutNode.LayoutState LookaheadMeasuring;
    public static final enum LayoutNode.LayoutState Measuring;

    private static final LayoutNode.LayoutState[] $values() [...] // Inlined contents

    static {
        LayoutNode.LayoutState.Measuring = new LayoutNode.LayoutState("Measuring", 0);
        LayoutNode.LayoutState.LookaheadMeasuring = new LayoutNode.LayoutState("LookaheadMeasuring", 1);
        LayoutNode.LayoutState.LayingOut = new LayoutNode.LayoutState("LayingOut", 2);
        LayoutNode.LayoutState.LookaheadLayingOut = new LayoutNode.LayoutState("LookaheadLayingOut", 3);
        LayoutNode.LayoutState.Idle = new LayoutNode.LayoutState("Idle", 4);
        LayoutNode.LayoutState.$VALUES = new LayoutNode.LayoutState[]{LayoutNode.LayoutState.Measuring, LayoutNode.LayoutState.LookaheadMeasuring, LayoutNode.LayoutState.LayingOut, LayoutNode.LayoutState.LookaheadLayingOut, LayoutNode.LayoutState.Idle};
    }

    private LayoutNode.LayoutState(String s, int v) {
        super(s, v);
    }

    public static LayoutNode.LayoutState valueOf(String s) {
        return (LayoutNode.LayoutState)Enum.valueOf(LayoutNode.LayoutState.class, s);
    }

    public static LayoutNode.LayoutState[] values() {
        return (LayoutNode.LayoutState[])LayoutNode.LayoutState.$VALUES.clone();
    }
}

