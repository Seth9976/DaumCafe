package net.daum.android.cafe.widget.cafelayout.tabbar.main;

import Ad.c;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B/\b\u0002\u0012\b\b\u0001\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001A\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0014\u001A\u00020\u0015R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\nj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "", "navId", "", "resourceOn", "resourceOff", "contentDescription", "<init>", "(Ljava/lang/String;IIIII)V", "getNavId", "()I", "getResourceOn", "getResourceOff", "getContentDescription", "HOME", "MY_CAFE", "OCAFE", "POPULAR", "MY_FEED", "MY_NOTICE", "isHomeMainTab", "", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MainTab extends Enum {
    private static final a $ENTRIES;
    private static final MainTab[] $VALUES;
    public static final c Companion;
    public static final enum MainTab HOME;
    public static final enum MainTab MY_CAFE;
    public static final enum MainTab MY_FEED;
    public static final enum MainTab MY_NOTICE;
    public static final enum MainTab OCAFE;
    public static final enum MainTab POPULAR;
    private final int contentDescription;
    private final int navId;
    private final int resourceOff;
    private final int resourceOn;

    private static final MainTab[] $values() [...] // Inlined contents

    static {
        MainTab.HOME = new MainTab("HOME", 0, T0.homeFragment, S0.ic_main_tab_home_on, S0.ic_main_tab_home_off, Z0.TabBar_button_desc_home);
        MainTab.MY_CAFE = new MainTab("MY_CAFE", 1, T0.myHomeFragment, S0.ic_main_tab_my_cafe_on, S0.ic_main_tab_my_cafe_off, Z0.TabBar_button_desc_my_cafe);
        MainTab.OCAFE = new MainTab("OCAFE", 2, T0.ocafeFragment, S0.ic_main_tab_ocafe_on, S0.ic_main_tab_ocafe_off, Z0.TabBar_button_desc_ocafe);
        MainTab.POPULAR = new MainTab("POPULAR", 3, T0.popularFragment, S0.ic_main_tab_popular_on, S0.ic_main_tab_popular_off, Z0.TabBar_button_desc_hot);
        MainTab.MY_FEED = new MainTab("MY_FEED", 4, T0.myFeedFragment, S0.ic_main_tab_my_feed_on, S0.ic_main_tab_my_feed_off, Z0.TabBar_button_desc_my_feed);
        MainTab.MY_NOTICE = new MainTab("MY_NOTICE", 5, T0.myNoticeFragment, S0.ic_main_tab_my_notice_on, S0.ic_main_tab_my_notice_off, Z0.TabBar_button_desc_my_notice);
        MainTab[] arr_mainTab = {MainTab.HOME, MainTab.MY_CAFE, MainTab.OCAFE, MainTab.POPULAR, MainTab.MY_FEED, MainTab.MY_NOTICE};
        MainTab.$VALUES = arr_mainTab;
        A.checkNotNullParameter(arr_mainTab, "entries");
        MainTab.$ENTRIES = new EnumEntriesList(arr_mainTab);
        MainTab.Companion = new c(null);
    }

    private MainTab(String s, int v, int v1, int v2, int v3, int v4) {
        super(s, v);
        this.navId = v1;
        this.resourceOn = v2;
        this.resourceOff = v3;
        this.contentDescription = v4;
    }

    public final int getContentDescription() {
        return this.contentDescription;
    }

    public static a getEntries() {
        return MainTab.$ENTRIES;
    }

    public final int getNavId() {
        return this.navId;
    }

    public final int getResourceOff() {
        return this.resourceOff;
    }

    public final int getResourceOn() {
        return this.resourceOn;
    }

    public final boolean isHomeMainTab() {
        return h0.listOf(new MainTab[]{MainTab.HOME, MainTab.MY_CAFE, MainTab.OCAFE, MainTab.POPULAR}).contains(this);
    }

    public static MainTab valueOf(String s) {
        return (MainTab)Enum.valueOf(MainTab.class, s);
    }

    public static MainTab[] values() {
        return (MainTab[])MainTab.$VALUES.clone();
    }
}

