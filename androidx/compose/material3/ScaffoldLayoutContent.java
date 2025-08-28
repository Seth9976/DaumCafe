package androidx.compose.material3;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/ScaffoldLayoutContent;", "", "(Ljava/lang/String;I)V", "TopBar", "MainContent", "Snackbar", "Fab", "BottomBar", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class ScaffoldLayoutContent extends Enum {
    private static final ScaffoldLayoutContent[] $VALUES;
    public static final enum ScaffoldLayoutContent BottomBar;
    public static final enum ScaffoldLayoutContent Fab;
    public static final enum ScaffoldLayoutContent MainContent;
    public static final enum ScaffoldLayoutContent Snackbar;
    public static final enum ScaffoldLayoutContent TopBar;

    private static final ScaffoldLayoutContent[] $values() [...] // Inlined contents

    static {
        ScaffoldLayoutContent.TopBar = new ScaffoldLayoutContent("TopBar", 0);
        ScaffoldLayoutContent.MainContent = new ScaffoldLayoutContent("MainContent", 1);
        ScaffoldLayoutContent.Snackbar = new ScaffoldLayoutContent("Snackbar", 2);
        ScaffoldLayoutContent.Fab = new ScaffoldLayoutContent("Fab", 3);
        ScaffoldLayoutContent.BottomBar = new ScaffoldLayoutContent("BottomBar", 4);
        ScaffoldLayoutContent.$VALUES = new ScaffoldLayoutContent[]{ScaffoldLayoutContent.TopBar, ScaffoldLayoutContent.MainContent, ScaffoldLayoutContent.Snackbar, ScaffoldLayoutContent.Fab, ScaffoldLayoutContent.BottomBar};
    }

    private ScaffoldLayoutContent(String s, int v) {
        super(s, v);
    }

    public static ScaffoldLayoutContent valueOf(String s) {
        return (ScaffoldLayoutContent)Enum.valueOf(ScaffoldLayoutContent.class, s);
    }

    public static ScaffoldLayoutContent[] values() {
        return (ScaffoldLayoutContent[])ScaffoldLayoutContent.$VALUES.clone();
    }
}

