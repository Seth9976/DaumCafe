package androidx.compose.ui.node;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"androidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction", "", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "<init>", "(Ljava/lang/String;I)V", "ContinueTraversal", "SkipSubtreeAndContinueTraversal", "CancelTraversal", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TraversableNode.Companion.TraverseDescendantsAction extends Enum {
    private static final TraversableNode.Companion.TraverseDescendantsAction[] $VALUES;
    public static final enum TraversableNode.Companion.TraverseDescendantsAction CancelTraversal;
    public static final enum TraversableNode.Companion.TraverseDescendantsAction ContinueTraversal;
    public static final enum TraversableNode.Companion.TraverseDescendantsAction SkipSubtreeAndContinueTraversal;

    private static final TraversableNode.Companion.TraverseDescendantsAction[] $values() [...] // Inlined contents

    static {
        TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal = new TraversableNode.Companion.TraverseDescendantsAction("ContinueTraversal", 0);
        TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal = new TraversableNode.Companion.TraverseDescendantsAction("SkipSubtreeAndContinueTraversal", 1);
        TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal = new TraversableNode.Companion.TraverseDescendantsAction("CancelTraversal", 2);
        TraversableNode.Companion.TraverseDescendantsAction.$VALUES = new TraversableNode.Companion.TraverseDescendantsAction[]{TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal, TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal, TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal};
    }

    private TraversableNode.Companion.TraverseDescendantsAction(String s, int v) {
        super(s, v);
    }

    public static TraversableNode.Companion.TraverseDescendantsAction valueOf(String s) {
        return (TraversableNode.Companion.TraverseDescendantsAction)Enum.valueOf(TraversableNode.Companion.TraverseDescendantsAction.class, s);
    }

    public static TraversableNode.Companion.TraverseDescendantsAction[] values() {
        return (TraversableNode.Companion.TraverseDescendantsAction[])TraversableNode.Companion.TraverseDescendantsAction.$VALUES.clone();
    }
}

