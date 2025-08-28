package androidx.compose.foundation.text.input.internal.undo;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;", "", "(Ljava/lang/String;I)V", "MergeIfPossible", "ClearHistory", "NeverMerge", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextFieldEditUndoBehavior extends Enum {
    private static final TextFieldEditUndoBehavior[] $VALUES;
    public static final enum TextFieldEditUndoBehavior ClearHistory;
    public static final enum TextFieldEditUndoBehavior MergeIfPossible;
    public static final enum TextFieldEditUndoBehavior NeverMerge;

    private static final TextFieldEditUndoBehavior[] $values() [...] // Inlined contents

    static {
        TextFieldEditUndoBehavior.MergeIfPossible = new TextFieldEditUndoBehavior("MergeIfPossible", 0);
        TextFieldEditUndoBehavior.ClearHistory = new TextFieldEditUndoBehavior("ClearHistory", 1);
        TextFieldEditUndoBehavior.NeverMerge = new TextFieldEditUndoBehavior("NeverMerge", 2);
        TextFieldEditUndoBehavior.$VALUES = new TextFieldEditUndoBehavior[]{TextFieldEditUndoBehavior.MergeIfPossible, TextFieldEditUndoBehavior.ClearHistory, TextFieldEditUndoBehavior.NeverMerge};
    }

    private TextFieldEditUndoBehavior(String s, int v) {
        super(s, v);
    }

    public static TextFieldEditUndoBehavior valueOf(String s) {
        return (TextFieldEditUndoBehavior)Enum.valueOf(TextFieldEditUndoBehavior.class, s);
    }

    public static TextFieldEditUndoBehavior[] values() {
        return (TextFieldEditUndoBehavior[])TextFieldEditUndoBehavior.$VALUES.clone();
    }
}

