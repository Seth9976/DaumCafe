package androidx.compose.foundation.text;

import Z.k;
import androidx.compose.runtime.o;
import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000E"}, d2 = {"Landroidx/compose/foundation/text/TextContextMenuItems;", "", "", "stringId", "<init>", "(Ljava/lang/String;II)V", "", "resolvedString", "(Landroidx/compose/runtime/o;I)Ljava/lang/String;", "I", "Cut", "Copy", "Paste", "SelectAll", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextContextMenuItems extends Enum {
    private static final TextContextMenuItems[] $VALUES;
    public static final enum TextContextMenuItems Copy;
    public static final enum TextContextMenuItems Cut;
    public static final enum TextContextMenuItems Paste;
    public static final enum TextContextMenuItems SelectAll;
    private final int stringId;

    private static final TextContextMenuItems[] $values() [...] // Inlined contents

    static {
        TextContextMenuItems.Cut = new TextContextMenuItems("Cut", 0, 0x1040003);
        TextContextMenuItems.Copy = new TextContextMenuItems("Copy", 1, 0x1040001);
        TextContextMenuItems.Paste = new TextContextMenuItems("Paste", 2, 0x104000B);
        TextContextMenuItems.SelectAll = new TextContextMenuItems("SelectAll", 3, 0x104000D);
        TextContextMenuItems.$VALUES = new TextContextMenuItems[]{TextContextMenuItems.Cut, TextContextMenuItems.Copy, TextContextMenuItems.Paste, TextContextMenuItems.SelectAll};
    }

    private TextContextMenuItems(String s, int v, int v1) {
        super(s, v);
        this.stringId = v1;
    }

    public final String resolvedString(o o0, int v) {
        return k.stringResource(this.stringId, o0, 0);
    }

    public static TextContextMenuItems valueOf(String s) {
        return (TextContextMenuItems)Enum.valueOf(TextContextMenuItems.class, s);
    }

    public static TextContextMenuItems[] values() {
        return (TextContextMenuItems[])TextContextMenuItems.$VALUES.clone();
    }
}

