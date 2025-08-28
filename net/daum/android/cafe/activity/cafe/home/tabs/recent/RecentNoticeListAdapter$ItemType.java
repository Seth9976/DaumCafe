package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/tabs/recent/RecentNoticeListAdapter$ItemType;", "", "<init>", "(Ljava/lang/String;I)V", "Notice", "NoticeHeader", "PlaceHolder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class RecentNoticeListAdapter.ItemType extends Enum {
    private static final a $ENTRIES;
    private static final RecentNoticeListAdapter.ItemType[] $VALUES;
    public static final q Companion;
    public static final enum RecentNoticeListAdapter.ItemType Notice;
    public static final enum RecentNoticeListAdapter.ItemType NoticeHeader;
    public static final enum RecentNoticeListAdapter.ItemType PlaceHolder;

    private static final RecentNoticeListAdapter.ItemType[] $values() [...] // Inlined contents

    static {
        RecentNoticeListAdapter.ItemType.Notice = new RecentNoticeListAdapter.ItemType("Notice", 0);
        RecentNoticeListAdapter.ItemType.NoticeHeader = new RecentNoticeListAdapter.ItemType("NoticeHeader", 1);
        RecentNoticeListAdapter.ItemType.PlaceHolder = new RecentNoticeListAdapter.ItemType("PlaceHolder", 2);
        RecentNoticeListAdapter.ItemType[] arr_recentNoticeListAdapter$ItemType = {RecentNoticeListAdapter.ItemType.Notice, RecentNoticeListAdapter.ItemType.NoticeHeader, RecentNoticeListAdapter.ItemType.PlaceHolder};
        RecentNoticeListAdapter.ItemType.$VALUES = arr_recentNoticeListAdapter$ItemType;
        A.checkNotNullParameter(arr_recentNoticeListAdapter$ItemType, "entries");
        RecentNoticeListAdapter.ItemType.$ENTRIES = new EnumEntriesList(arr_recentNoticeListAdapter$ItemType);
        RecentNoticeListAdapter.ItemType.Companion = new q(null);
    }

    private RecentNoticeListAdapter.ItemType(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return RecentNoticeListAdapter.ItemType.$ENTRIES;
    }

    public static RecentNoticeListAdapter.ItemType valueOf(String s) {
        return (RecentNoticeListAdapter.ItemType)Enum.valueOf(RecentNoticeListAdapter.ItemType.class, s);
    }

    public static RecentNoticeListAdapter.ItemType[] values() {
        return (RecentNoticeListAdapter.ItemType[])RecentNoticeListAdapter.ItemType.$VALUES.clone();
    }
}

