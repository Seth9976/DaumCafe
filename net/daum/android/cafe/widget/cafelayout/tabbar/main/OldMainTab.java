package net.daum.android.cafe.widget.cafelayout.tabbar.main;

import Ad.i;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/OldMainTab;", "", "<init>", "(Ljava/lang/String;I)V", "HOME", "MY_CAFE", "POPULAR", "MY_FEED", "MY_NOTICE", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OldMainTab extends Enum {
    private static final a $ENTRIES;
    private static final OldMainTab[] $VALUES;
    public static final i Companion;
    public static final enum OldMainTab HOME;
    public static final enum OldMainTab MY_CAFE;
    public static final enum OldMainTab MY_FEED;
    public static final enum OldMainTab MY_NOTICE;
    public static final enum OldMainTab POPULAR;

    private static final OldMainTab[] $values() [...] // Inlined contents

    static {
        OldMainTab.HOME = new OldMainTab("HOME", 0);
        OldMainTab.MY_CAFE = new OldMainTab("MY_CAFE", 1);
        OldMainTab.POPULAR = new OldMainTab("POPULAR", 2);
        OldMainTab.MY_FEED = new OldMainTab("MY_FEED", 3);
        OldMainTab.MY_NOTICE = new OldMainTab("MY_NOTICE", 4);
        OldMainTab[] arr_oldMainTab = {OldMainTab.HOME, OldMainTab.MY_CAFE, OldMainTab.POPULAR, OldMainTab.MY_FEED, OldMainTab.MY_NOTICE};
        OldMainTab.$VALUES = arr_oldMainTab;
        A.checkNotNullParameter(arr_oldMainTab, "entries");
        OldMainTab.$ENTRIES = new EnumEntriesList(arr_oldMainTab);
        OldMainTab.Companion = new i(null);
    }

    private OldMainTab(String s, int v) {
        super(s, v);
    }

    public static final OldMainTab get(int v) {
        return OldMainTab.Companion.get(v);
    }

    public static a getEntries() {
        return OldMainTab.$ENTRIES;
    }

    public static OldMainTab valueOf(String s) {
        return (OldMainTab)Enum.valueOf(OldMainTab.class, s);
    }

    public static OldMainTab[] values() {
        return (OldMainTab[])OldMainTab.$VALUES.clone();
    }
}

