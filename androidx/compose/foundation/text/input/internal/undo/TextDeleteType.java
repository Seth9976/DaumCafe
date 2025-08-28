package androidx.compose.foundation.text.input.internal.undo;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/TextDeleteType;", "", "(Ljava/lang/String;I)V", "Start", "End", "Inner", "NotByUser", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextDeleteType extends Enum {
    private static final TextDeleteType[] $VALUES;
    public static final enum TextDeleteType End;
    public static final enum TextDeleteType Inner;
    public static final enum TextDeleteType NotByUser;
    public static final enum TextDeleteType Start;

    private static final TextDeleteType[] $values() [...] // Inlined contents

    static {
        TextDeleteType.Start = new TextDeleteType("Start", 0);
        TextDeleteType.End = new TextDeleteType("End", 1);
        TextDeleteType.Inner = new TextDeleteType("Inner", 2);
        TextDeleteType.NotByUser = new TextDeleteType("NotByUser", 3);
        TextDeleteType.$VALUES = new TextDeleteType[]{TextDeleteType.Start, TextDeleteType.End, TextDeleteType.Inner, TextDeleteType.NotByUser};
    }

    private TextDeleteType(String s, int v) {
        super(s, v);
    }

    public static TextDeleteType valueOf(String s) {
        return (TextDeleteType)Enum.valueOf(TextDeleteType.class, s);
    }

    public static TextDeleteType[] values() {
        return (TextDeleteType[])TextDeleteType.$VALUES.clone();
    }
}

