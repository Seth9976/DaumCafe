package androidx.compose.ui.platform;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/platform/TextToolbarStatus;", "", "(Ljava/lang/String;I)V", "Shown", "Hidden", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
public final class TextToolbarStatus extends Enum {
    private static final TextToolbarStatus[] $VALUES;
    public static final enum TextToolbarStatus Hidden;
    public static final enum TextToolbarStatus Shown;

    private static final TextToolbarStatus[] $values() [...] // Inlined contents

    static {
        TextToolbarStatus.Shown = new TextToolbarStatus("Shown", 0);
        TextToolbarStatus.Hidden = new TextToolbarStatus("Hidden", 1);
        TextToolbarStatus.$VALUES = new TextToolbarStatus[]{TextToolbarStatus.Shown, TextToolbarStatus.Hidden};
    }

    private TextToolbarStatus(String s, int v) {
        super(s, v);
    }

    public static TextToolbarStatus valueOf(String s) {
        return (TextToolbarStatus)Enum.valueOf(TextToolbarStatus.class, s);
    }

    public static TextToolbarStatus[] values() {
        return (TextToolbarStatus[])TextToolbarStatus.$VALUES.clone();
    }
}

