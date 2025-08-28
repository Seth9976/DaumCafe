package net.daum.android.cafe.widget.cafelayout.tabbar;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/tabbar/TabBarButton$Type;", "", "<init>", "(Ljava/lang/String;I)V", "APPLY_START", "APPLY_TERMINATED", "DELETE", "EDIT", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TabBarButton.Type extends Enum {
    private static final a $ENTRIES;
    private static final TabBarButton.Type[] $VALUES;
    public static final enum TabBarButton.Type APPLY_START;
    public static final enum TabBarButton.Type APPLY_TERMINATED;
    public static final enum TabBarButton.Type DELETE;
    public static final enum TabBarButton.Type EDIT;

    private static final TabBarButton.Type[] $values() [...] // Inlined contents

    static {
        TabBarButton.Type.APPLY_START = new TabBarButton.Type("APPLY_START", 0);
        TabBarButton.Type.APPLY_TERMINATED = new TabBarButton.Type("APPLY_TERMINATED", 1);
        TabBarButton.Type.DELETE = new TabBarButton.Type("DELETE", 2);
        TabBarButton.Type.EDIT = new TabBarButton.Type("EDIT", 3);
        TabBarButton.Type[] arr_tabBarButton$Type = {TabBarButton.Type.APPLY_START, TabBarButton.Type.APPLY_TERMINATED, TabBarButton.Type.DELETE, TabBarButton.Type.EDIT};
        TabBarButton.Type.$VALUES = arr_tabBarButton$Type;
        A.checkNotNullParameter(arr_tabBarButton$Type, "entries");
        TabBarButton.Type.$ENTRIES = new EnumEntriesList(arr_tabBarButton$Type);
    }

    private TabBarButton.Type(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return TabBarButton.Type.$ENTRIES;
    }

    public static TabBarButton.Type valueOf(String s) {
        return (TabBarButton.Type)Enum.valueOf(TabBarButton.Type.class, s);
    }

    public static TabBarButton.Type[] values() {
        return (TabBarButton.Type[])TabBarButton.Type.$VALUES.clone();
    }
}

