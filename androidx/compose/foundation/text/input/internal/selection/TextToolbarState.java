package androidx.compose.foundation.text.input.internal.selection;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;", "", "(Ljava/lang/String;I)V", "None", "Cursor", "Selection", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextToolbarState extends Enum {
    private static final TextToolbarState[] $VALUES;
    public static final enum TextToolbarState Cursor;
    public static final enum TextToolbarState None;
    public static final enum TextToolbarState Selection;

    private static final TextToolbarState[] $values() [...] // Inlined contents

    static {
        TextToolbarState.None = new TextToolbarState("None", 0);
        TextToolbarState.Cursor = new TextToolbarState("Cursor", 1);
        TextToolbarState.Selection = new TextToolbarState("Selection", 2);
        TextToolbarState.$VALUES = new TextToolbarState[]{TextToolbarState.None, TextToolbarState.Cursor, TextToolbarState.Selection};
    }

    private TextToolbarState(String s, int v) {
        super(s, v);
    }

    public static TextToolbarState valueOf(String s) {
        return (TextToolbarState)Enum.valueOf(TextToolbarState.class, s);
    }

    public static TextToolbarState[] values() {
        return (TextToolbarState[])TextToolbarState.$VALUES.clone();
    }
}

