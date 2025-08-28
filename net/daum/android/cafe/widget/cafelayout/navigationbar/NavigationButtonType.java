package net.daum.android.cafe.widget.cafelayout.navigationbar;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/navigationbar/NavigationButtonType;", "", "<init>", "(Ljava/lang/String;I)V", "SHOW_ALL", "BACK", "BOOKMARK", "CREATE", "CLOSE", "DOWNLOAD", "DRAFT", "EDIT", "FAVORITE", "INFO", "MENU", "MORE", "NOTICE", "OK", "PROFILE", "REFRESH", "REPORT", "SEARCH", "WRITE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NavigationButtonType extends Enum {
    private static final a $ENTRIES;
    private static final NavigationButtonType[] $VALUES;
    public static final enum NavigationButtonType BACK;
    public static final enum NavigationButtonType BOOKMARK;
    public static final enum NavigationButtonType CLOSE;
    public static final enum NavigationButtonType CREATE;
    public static final enum NavigationButtonType DOWNLOAD;
    public static final enum NavigationButtonType DRAFT;
    public static final enum NavigationButtonType EDIT;
    public static final enum NavigationButtonType FAVORITE;
    public static final enum NavigationButtonType INFO;
    public static final enum NavigationButtonType MENU;
    public static final enum NavigationButtonType MORE;
    public static final enum NavigationButtonType NOTICE;
    public static final enum NavigationButtonType OK;
    public static final enum NavigationButtonType PROFILE;
    public static final enum NavigationButtonType REFRESH;
    public static final enum NavigationButtonType REPORT;
    public static final enum NavigationButtonType SEARCH;
    public static final enum NavigationButtonType SHOW_ALL;
    public static final enum NavigationButtonType WRITE;

    private static final NavigationButtonType[] $values() [...] // Inlined contents

    static {
        NavigationButtonType.SHOW_ALL = new NavigationButtonType("SHOW_ALL", 0);
        NavigationButtonType.BACK = new NavigationButtonType("BACK", 1);
        NavigationButtonType.BOOKMARK = new NavigationButtonType("BOOKMARK", 2);
        NavigationButtonType.CREATE = new NavigationButtonType("CREATE", 3);
        NavigationButtonType.CLOSE = new NavigationButtonType("CLOSE", 4);
        NavigationButtonType.DOWNLOAD = new NavigationButtonType("DOWNLOAD", 5);
        NavigationButtonType.DRAFT = new NavigationButtonType("DRAFT", 6);
        NavigationButtonType.EDIT = new NavigationButtonType("EDIT", 7);
        NavigationButtonType.FAVORITE = new NavigationButtonType("FAVORITE", 8);
        NavigationButtonType.INFO = new NavigationButtonType("INFO", 9);
        NavigationButtonType.MENU = new NavigationButtonType("MENU", 10);
        NavigationButtonType.MORE = new NavigationButtonType("MORE", 11);
        NavigationButtonType.NOTICE = new NavigationButtonType("NOTICE", 12);
        NavigationButtonType.OK = new NavigationButtonType("OK", 13);
        NavigationButtonType.PROFILE = new NavigationButtonType("PROFILE", 14);
        NavigationButtonType.REFRESH = new NavigationButtonType("REFRESH", 15);
        NavigationButtonType.REPORT = new NavigationButtonType("REPORT", 16);
        NavigationButtonType.SEARCH = new NavigationButtonType("SEARCH", 17);
        NavigationButtonType.WRITE = new NavigationButtonType("WRITE", 18);
        NavigationButtonType[] arr_navigationButtonType = {NavigationButtonType.SHOW_ALL, NavigationButtonType.BACK, NavigationButtonType.BOOKMARK, NavigationButtonType.CREATE, NavigationButtonType.CLOSE, NavigationButtonType.DOWNLOAD, NavigationButtonType.DRAFT, NavigationButtonType.EDIT, NavigationButtonType.FAVORITE, NavigationButtonType.INFO, NavigationButtonType.MENU, NavigationButtonType.MORE, NavigationButtonType.NOTICE, NavigationButtonType.OK, NavigationButtonType.PROFILE, NavigationButtonType.REFRESH, NavigationButtonType.REPORT, NavigationButtonType.SEARCH, NavigationButtonType.WRITE};
        NavigationButtonType.$VALUES = arr_navigationButtonType;
        A.checkNotNullParameter(arr_navigationButtonType, "entries");
        NavigationButtonType.$ENTRIES = new EnumEntriesList(arr_navigationButtonType);
    }

    private NavigationButtonType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return NavigationButtonType.$ENTRIES;
    }

    public static NavigationButtonType valueOf(String s) {
        return (NavigationButtonType)Enum.valueOf(NavigationButtonType.class, s);
    }

    public static NavigationButtonType[] values() {
        return (NavigationButtonType[])NavigationButtonType.$VALUES.clone();
    }
}

