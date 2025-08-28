package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionHandleAnchor;", "", "(Ljava/lang/String;I)V", "Left", "Middle", "Right", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class SelectionHandleAnchor extends Enum {
    private static final SelectionHandleAnchor[] $VALUES;
    public static final enum SelectionHandleAnchor Left;
    public static final enum SelectionHandleAnchor Middle;
    public static final enum SelectionHandleAnchor Right;

    private static final SelectionHandleAnchor[] $values() [...] // Inlined contents

    static {
        SelectionHandleAnchor.Left = new SelectionHandleAnchor("Left", 0);
        SelectionHandleAnchor.Middle = new SelectionHandleAnchor("Middle", 1);
        SelectionHandleAnchor.Right = new SelectionHandleAnchor("Right", 2);
        SelectionHandleAnchor.$VALUES = new SelectionHandleAnchor[]{SelectionHandleAnchor.Left, SelectionHandleAnchor.Middle, SelectionHandleAnchor.Right};
    }

    private SelectionHandleAnchor(String s, int v) {
        super(s, v);
    }

    public static SelectionHandleAnchor valueOf(String s) {
        return (SelectionHandleAnchor)Enum.valueOf(SelectionHandleAnchor.class, s);
    }

    public static SelectionHandleAnchor[] values() {
        return (SelectionHandleAnchor[])SelectionHandleAnchor.$VALUES.clone();
    }
}

