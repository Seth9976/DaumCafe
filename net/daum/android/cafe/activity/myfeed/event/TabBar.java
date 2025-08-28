package net.daum.android.cafe.activity.myfeed.event;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/event/TabBar;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "EDIT_BOOKMARK", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TabBar extends Enum {
    private static final a $ENTRIES;
    private static final TabBar[] $VALUES;
    public static final enum TabBar DEFAULT;
    public static final enum TabBar EDIT_BOOKMARK;

    private static final TabBar[] $values() [...] // Inlined contents

    static {
        TabBar.DEFAULT = new TabBar("DEFAULT", 0);
        TabBar.EDIT_BOOKMARK = new TabBar("EDIT_BOOKMARK", 1);
        TabBar[] arr_tabBar = {TabBar.DEFAULT, TabBar.EDIT_BOOKMARK};
        TabBar.$VALUES = arr_tabBar;
        A.checkNotNullParameter(arr_tabBar, "entries");
        TabBar.$ENTRIES = new EnumEntriesList(arr_tabBar);
    }

    private TabBar(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TabBar.$ENTRIES;
    }

    public static TabBar valueOf(String s) {
        return (TabBar)Enum.valueOf(TabBar.class, s);
    }

    public static TabBar[] values() {
        return (TabBar[])TabBar.$VALUES.clone();
    }
}

